package com.musichub.service;

import com.musichub.dao.PlaylistDao;
import com.musichub.entity.Playlist;

import java.util.List;

public class PlaylistService {
    private PlaylistDao playlistDao = new PlaylistDao();

    public boolean create(Playlist playlist) {
        return playlistDao.create(playlist);
    }

    public List<Playlist> getByUserId(int userId) {
        return playlistDao.getByUserId(userId);
    }

    public boolean addMusic(int playlistId, int musicId) {
        return playlistDao.addMusic(playlistId, musicId);
    }

    public boolean removeMusic(int playlistId, int musicId) {
        return playlistDao.removeMusic(playlistId, musicId);
    }
}