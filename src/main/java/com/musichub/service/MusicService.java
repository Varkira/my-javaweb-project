package com.musichub.service;

import com.musichub.dao.MusicDao;
import com.musichub.entity.Music;

import java.util.List;

public class MusicService {
    private MusicDao musicDao = new MusicDao();

    public List<Music> getAll() {
        return musicDao.getAll();
    }

    public Music getById(int id) {
        return musicDao.getById(id);
    }

    public boolean add(Music music) {
        return musicDao.add(music);
    }

    public List<Music> search(String keyword) {
        return musicDao.search(keyword);
    }
}