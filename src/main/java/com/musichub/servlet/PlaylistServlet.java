package com.musichub.servlet;

import com.google.gson.Gson;
import com.musichub.entity.Playlist;
import com.musichub.entity.User;
import com.musichub.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;


public class PlaylistServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            sendError(resp, "请登录");
            return;
        }

        String action = req.getParameter("action");
        if ("create".equals(action)) {
            createPlaylist(req, resp, user);
        } else if ("delete".equals(action)) {
            deletePlaylist(req, resp, user);
        }
    }

    private void createPlaylist(HttpServletRequest req, HttpServletResponse resp, User user) throws IOException {
        String name = req.getParameter("name");
        boolean isPublic = "true".equals(req.getParameter("isPublic"));

        String sql = "INSERT INTO playlist(name, user_id, is_public) VALUES(?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setInt(2, user.getId());
            ps.setBoolean(3, isPublic);
            ps.executeUpdate();
            sendSuccess(resp, "创建成功");
        } catch (Exception e) {
            e.printStackTrace();
            sendError(resp, "创建失败");
        }
    }

    private void deletePlaylist(HttpServletRequest req, HttpServletResponse resp, User user) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String sql = "DELETE FROM playlist WHERE id = ? AND user_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, user.getId());
            ps.executeUpdate();
            sendSuccess(resp, "删除成功");
        } catch (Exception e) {
            sendError(resp, "删除失败");
        }
    }

    private void sendSuccess(HttpServletResponse resp, String msg) throws IOException {
        Map<String, Object> map = new HashMap<>();
        map.put("success", true);
        map.put("msg", msg);
        resp.getWriter().write(gson.toJson(map));
    }

    private void sendError(HttpServletResponse resp, String msg) throws IOException {
        Map<String, Object> map = new HashMap<>();
        map.put("success", false);
        map.put("msg", msg);
        resp.getWriter().write(gson.toJson(map));
    }
}