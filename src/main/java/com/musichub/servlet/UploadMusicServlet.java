package com.musichub.servlet;

import com.musichub.entity.Music;
import com.musichub.entity.User;
import com.musichub.service.MusicService;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;


@MultipartConfig
public class UploadMusicServlet extends HttpServlet {
    private MusicService musicService = new MusicService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Part musicPart = req.getPart("musicFile");
        Part lyricPart = req.getPart("lyricFile");
        Part coverPart = req.getPart("coverFile");

        String musicName = getFileName(musicPart);
        String lyricName = lyricPart != null ? getFileName(lyricPart) : null;
        String coverName = coverPart != null ? getFileName(coverPart) : null;

        String musicPath = saveFile(musicPart, "music");
        String lyricPath = lyricPart != null ? saveFile(lyricPart, "lyric") : null;
        String coverPath = coverPart != null ? saveFile(coverPart, "images") : null;

        Music music = new Music();
        music.setTitle(req.getParameter("title"));
        music.setArtist(req.getParameter("artist"));
        music.setAlbum(req.getParameter("album"));
        music.setDuration(0); // 可通过解析文件获取
        music.setFilePath("/" + musicPath);
        music.setLyricPath(lyricPath != null ? "/" + lyricPath : null);
        music.setCoverPath(coverPath != null ? "/" + coverPath : null);
        music.setUploaderId(user.getId());

        musicService.add(music);
        resp.sendRedirect("admin/music.jsp");
    }

    private String getFileName(Part part) {
        String header = part.getHeader("content-disposition");
        return header.substring(header.lastIndexOf("=") + 2, header.length() - 1);
    }

    private String saveFile(Part part, String dir) throws IOException {
        if (part == null || part.getSize() == 0) return null;
        String fileName = getFileName(part);
        String savePath = getServletContext().getRealPath("/") + dir + "/" + fileName;
        part.write(savePath);
        return dir + "/" + fileName;
    }
}