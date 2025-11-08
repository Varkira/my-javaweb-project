package com.musichub.dao;

import com.musichub.entity.Music;
import com.musichub.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MusicDao {

    public List<Music> getAll() {
        List<Music> list = new ArrayList<>();
        String sql = "SELECT * FROM music ORDER BY upload_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(getMusicFromRs(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Music getById(int id) {
        String sql = "SELECT * FROM music WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return getMusicFromRs(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean add(Music music) {
        String sql = "INSERT INTO music(title, artist, album, duration, file_path, lyric_path, cover_path, uploader_id) " +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, music.getTitle());
            ps.setString(2, music.getArtist());
            ps.setString(3, music.getAlbum());
            ps.setInt(4, music.getDuration());
            ps.setString(5, music.getFilePath());
            ps.setString(6, music.getLyricPath());
            ps.setString(7, music.getCoverPath());
            ps.setInt(8, music.getUploaderId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Music> search(String keyword) {
        List<Music> list = new ArrayList<>();
        String sql = "SELECT * FROM music WHERE title LIKE ? OR artist LIKE ? OR album LIKE ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(getMusicFromRs(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Music getMusicFromRs(ResultSet rs) throws SQLException {
        Music m = new Music();
        m.setId(rs.getInt("id"));
        m.setTitle(rs.getString("title"));
        m.setArtist(rs.getString("artist"));
        m.setAlbum(rs.getString("album"));
        m.setDuration(rs.getInt("duration"));
        m.setFilePath(rs.getString("file_path"));
        m.setLyricPath(rs.getString("lyric_path"));
        m.setCoverPath(rs.getString("cover_path"));
        m.setPlayCount(rs.getInt("play_count"));
        m.setUploadTime(rs.getString("upload_time"));
        m.setUploaderId(rs.getInt("uploader_id"));
        return m;
    }
}