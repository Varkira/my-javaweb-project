package com.musichub.servlet;

import com.google.gson.Gson;
import com.musichub.entity.User;
import com.musichub.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class LoginServlet extends HttpServlet {
    private UserService userService = new UserService();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember");

        User user = userService.login(username, password);
        Map<String, Object> result = new HashMap<>();

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            if ("on".equals(remember)) {
                Cookie c1 = new Cookie("username", username);
                Cookie c2 = new Cookie("password", password);
                c1.setMaxAge(7 * 24 * 3600);
                c2.setMaxAge(7 * 24 * 3600);
                resp.addCookie(c1);
                resp.addCookie(c2);
            }

            result.put("success", true);
            result.put("msg", "登录成功");
        } else {
            result.put("success", false);
            result.put("msg", "用户名或密码错误");
        }

        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(gson.toJson(result));
    }
}