<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.musichub.entity.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null && !request.getRequestURI().contains("login") && !request.getRequestURI().contains("register")) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<div id="header">
    <a href="index.jsp"><h1>MusicHub</h1></a>
    <nav>
        <a href="index.jsp">首页</a>
        <a href="playlist.jsp">歌单</a>
        <a href="favorite.jsp">收藏</a>
        <a href="history.jsp">历史</a>
        <% if (user != null && user.getId() == 1) { %>
        <a href="admin/music.jsp">管理</a>
        <% } %>
        <span>欢迎，<%= user != null ? user.getUsername() : "游客" %></span>
        <a href="logout.jsp">退出</a>
    </nav>
</div>
