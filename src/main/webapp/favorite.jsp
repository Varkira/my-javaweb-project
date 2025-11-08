<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>我的收藏 - MusicHub</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/jquery-3.7.1.min.js"></script>
</head>
<body>
<jsp:include page="header.jsp"/>
<div class="container">
    <h2>我的收藏</h2>
    <div id="favorite-list"></div>
</div>

<script>
    $.get('FavoriteListServlet', function (data) {
        let html = '';
        data.forEach(m => {
            html += `
                <div class="music-item">
                    <img src="${m.coverPath || 'images/default.jpg'}" width="50">
                    <span>${m.title} - ${m.artist}</span>
                    <button onclick="removeFavorite(${m.id})">取消收藏</button>
                </div>`;
        });
        $('#favorite-list').html(html);
    });

    function removeFavorite(id) {
        $.post('FavoriteServlet', {action: 'remove', musicId: id}, function () {
            location.reload();
        });
    }
</script>
</body>
</html>