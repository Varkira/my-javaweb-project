package com.musichub.servlet;

import com.google.gson.Gson;
import com.musichub.entity.Music;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class HistoryListServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<Map<String, Object>> list = new ArrayList<>();
        String sql = """
            SELECT h.play_time, m.*
            FROM play_history h
            JOIN music m ON h.music_id = m.id
            WHERE h.user_id = ?
            ORDER BY h.play_time DESC
            LIMIT 50
            """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, user.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("playTime", rs.getString("play_time"));
                map.put("music", getMusicFromRs(rs));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(gson.toJson(list));
    }

    private Music getMusicFromRs(ResultSet rs) throws Exception {
        Music m = new Music();
        m.setId(rs.getInt("id"));
        m.setTitle(rs.getString("title"));
        m.setArtist(rs.getString("artist"));
        m.setFilePath(rs.getString("file_path"));
        m.setCoverPath(rs.getString("cover_path"));
        return m;
    }
}