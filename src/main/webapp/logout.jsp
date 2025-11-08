<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    session.invalidate();
    // 清除 Cookie
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie c : cookies) {
            if ("username".equals(c.getName()) || "password".equals(c.getName())) {
                c.setMaxAge(0);
                c.setPath("/");
                response.addCookie(c);
            }
        }
    }
    response.sendRedirect("login.jsp");
%>