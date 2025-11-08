<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户管理 - 后台</title>
    <link rel="stylesheet" href="../css/style.css">
    <script src="../js/jquery-3.7.1.min.js"></script>
</head>
<body>
<jsp:include page="admin-header.jsp"/>
<div class="container">
    <h2>用户管理</h2>
    <div id="user-list"></div>
</div>

<script>
    $.get('../AdminUserServlet', function (data) {
        let html = '<table><tr><th>ID</th><th>用户名</th><th>邮箱</th><th>状态</th><th>操作</th></tr>';
        data.forEach(u => {
            html += `<tr>
                <td>${u.id}</td>
                <td>${u.username}</td>
                <td>${u.email}</td>
                <td>${u.status === 1 ? '正常' : '禁用'}</td>
                <td>
                    <button onclick="toggleUser(${u.id}, ${u.status})">
                        ${u.status === 1 ? '禁用' : '启用'}
                    </button>
                </td>
            </tr>`;
        });
        html += '</table>';
        $('#user-list').html(html);
    });

    function toggleUser(id, status) {
        $.post('../AdminUserServlet', {action: 'toggle', id}, function () {
            location.reload();
        });
    }
</script>
</body>
</html>