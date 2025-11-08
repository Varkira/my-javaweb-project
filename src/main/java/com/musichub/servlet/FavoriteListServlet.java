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
import java.util.List;


public class FavoriteListServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<Music> list = new ArrayList<>();
        String sql = """
            SELECT m.* FROM music m
            JOIN favorite f ON m.id = f.music_id
            WHERE f.user_id = ?
            ORDER BY f.create_time DESC
            """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, user.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(getMusicFromRs(rs));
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
        m.setAlbum(rs.getString("album"));
        m.setDuration(rs.getInt("duration"));
        m.setFilePath(rs.getString("file_path"));
        m.setLyricPath(rs.getString("lyric_path"));
        m.setCoverPath(rs.getString("cover_path"));
        return m;
    }
}