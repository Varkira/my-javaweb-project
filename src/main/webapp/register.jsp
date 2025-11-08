<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册 - MusicHub</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/jquery-3.7.1.min.js"></script>
</head>
<body class="auth-body">
<div class="auth-container">
    <h2>注册 MusicHub</h2>
    <form id="registerForm">
        <input type="text" name="username" placeholder="用户名" required>
        <input type="email" name="email" placeholder="邮箱" required>
        <input type="password" name="password" placeholder="密码" required>
        <input type="password" name="confirm" placeholder="确认密码" required>
        <button type="button" onclick="register()">注册</button>
    </form>
    <p>已有账号？<a href="login.jsp">立即登录</a></p>
</div>

<script>
    function register() {
        const pwd = $('[name="password"]').val();
        const confirm = $('[name="confirm"]').val();
        if (pwd !== confirm) {
            alert('两次密码不一致');
            return;
        }
        $.post('RegisterServlet', $('#registerForm').serialize(), function (res) {
            if (res.success) {
                alert('注册成功，请登录');
                location.href = 'login.jsp';
            } else {
                alert(res.msg);
            }
        }, 'json');
    }
</script>
</body>
</html>