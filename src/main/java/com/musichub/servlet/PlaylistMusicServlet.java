package com.musichub.servlet;

import com.google.gson.Gson;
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
import java.util.HashMap;
import java.util.Map;


public class PlaylistMusicServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            sendError(resp, "请登录");
            return;
        }

        String action = req.getParameter("action");
        int playlistId = Integer.parseInt(req.getParameter("playlistId"));
        int musicId = Integer.parseInt(req.getParameter("musicId"));

        String sql = "";
        if ("add".equals(action)) {
            sql = "INSERT IGNORE INTO playlist_music(playlist_id, music_id) VALUES(?, ?)";
        } else if ("remove".equals(action)) {
            sql = "DELETE FROM playlist_music WHERE playlist_id = ? AND music_id = ?";
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlistId);
            ps.setInt(2, musicId);
            boolean success = ps.executeUpdate() > 0;
            sendResult(resp, success);
        } catch (Exception e) {
            e.printStackTrace();
            sendError(resp, "操作失败");
        }
    }

    private void sendResult(HttpServletResponse resp, boolean success) throws IOException {
        Map<String, Object> map = new HashMap<>();
        map.put("success", success);
        resp.getWriter().write(gson.toJson(map));
    }

    private void sendError(HttpServletResponse resp, String msg) throws IOException {
        Map<String, Object> map = new HashMap<>();
        map.put("success", false);
        map.put("msg", msg);
        resp.getWriter().write(gson.toJson(map));
    }
}