package com.musichub.servlet;

import com.google.gson.Gson;
import com.musichub.entity.Music;
import com.musichub.service.MusicService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public class MusicListServlet extends HttpServlet {
    private MusicService musicService = new MusicService();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        List<Music> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            System.out.println("1");
            list = musicService.search(keyword);

        } else {
            System.out.println("2");
            list = musicService.getAll();

        }
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(gson.toJson(list));
    }
}