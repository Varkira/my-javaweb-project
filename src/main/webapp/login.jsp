<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录 - MusicHub</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/jquery-3.7.1.min.js"></script>
</head>
<body class="auth-body">
<div class="auth-container">
    <h2>登录 MusicHub</h2>
    <form id="loginForm">
        <input type="text" name="username" placeholder="用户名" required>
        <input type="password" name="password" placeholder="密码" required>
        <label>记住密码<input type="checkbox" name="remember"></label>
        <button type="button" onclick="login()">登录</button>
    </form>
    <p>没有账号？<a href="register.jsp">立即注册</a></p>
    <p>或者-<a href="index.jsp">游客登录</a></p>
</div>

<script>
    $(function () {
        // 记住密码回填
        const cookies = document.cookie.split(';');
        cookies.forEach(c => {
            const [k, v] = c.trim().split('=');
            if (k === 'username') $('[name="username"]').val(decodeURIComponent(v));
            if (k === 'password') $('[name="password"]').val(decodeURIComponent(v));
        });
    });

    function login() {
        $.post('LoginServlet', $('#loginForm').serialize(), function (res) {
            if (res.success) {
                location.href = 'index.jsp';
            } else {
                alert(res.msg);
            }
        }, 'json');
    }
</script>
</body>
</html>