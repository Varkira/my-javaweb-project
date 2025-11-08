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
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class PlaylistListServlet extends HttpServlet {

    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 设置响应格式
        resp.setContentType("application/json;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        // 获取当前登录用户
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            // 未登录 → 返回错误
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"success\":false,\"msg\":\"请先登录\"}");
            return;
        }

        // 查询用户歌单
        List<Playlist> playlists = new ArrayList<>();
        String sql = "SELECT id, name, is_public, create_time FROM playlist WHERE user_id = ? ORDER BY create_time DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, user.getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Playlist p = new Playlist();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPublic(rs.getBoolean("is_public"));
                    p.setCreateTime(rs.getString("create_time"));
                    playlists.add(p);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"success\":false,\"msg\":\"服务器错误\"}");
            return;
        }

        // 返回 JSON 数据
        resp.getWriter().write(gson.toJson(playlists));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp); // POST 也支持
    }
}