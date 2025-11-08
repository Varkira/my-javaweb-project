package com.musichub.dao;

import com.musichub.entity.Playlist;
import com.musichub.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistDao {

    public boolean create(Playlist playlist) {
        String sql = "INSERT INTO playlist(name, user_id, is_public) VALUES(?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, playlist.getName());
            ps.setInt(2, playlist.getUserId());
            ps.setBoolean(3, playlist.isPublic());
            if (ps.executeUpdate() > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    playlist.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Playlist> getByUserId(int userId) {
        List<Playlist> list = new ArrayList<>();
        String sql = "SELECT * FROM playlist WHERE user_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(getPlaylistFromRs(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addMusic(int playlistId, int musicId) {
        String sql = "INSERT IGNORE INTO playlist_music(playlist_id, music_id) VALUES(?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlistId);
            ps.setInt(2, musicId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean removeMusic(int playlistId, int musicId) {
        String sql = "DELETE FROM playlist_music WHERE playlist_id = ? AND music_id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, playlistId);
            ps.setInt(2, musicId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Playlist getPlaylistFromRs(ResultSet rs) throws SQLException {
        Playlist p = new Playlist();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setUserId(rs.getInt("user_id"));
        p.setPublic(rs.getBoolean("is_public"));
        p.setCreateTime(rs.getString("create_time"));
        return p;
    }
}