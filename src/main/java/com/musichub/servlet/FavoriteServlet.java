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
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;


public class FavoriteServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            sendError(resp, "请先登录");
            return;
        }

        String action = req.getParameter("action");
        int musicId = Integer.parseInt(req.getParameter("musicId"));

        Map<String, Object> result = new HashMap<>();
        String sql = "";
        if ("add".equals(action)) {
            sql = "INSERT IGNORE INTO favorite(user_id, music_id) VALUES(?, ?)";
        } else if ("remove".equals(action)) {
            sql = "DELETE FROM favorite WHERE user_id = ? AND music_id = ?";
        } else {
            sendError(resp, "无效操作");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, user.getId());
            ps.setInt(2, musicId);
            boolean success = ps.executeUpdate() > 0;
            result.put("success", success);
            result.put("msg", success ? "操作成功" : "操作失败");
        } catch (SQLException e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("msg", "数据库错误");
        }

        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(gson.toJson(result));
    }

    private void sendError(HttpServletResponse resp, String msg) throws IOException {
        Map<String, Object> map = new HashMap<>();
        map.put("success", false);
        map.put("msg", msg);
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(new Gson().toJson(map));
    }
}