<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>播放历史 - MusicHub</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/jquery-3.7.1.min.js"></script>
</head>
<body>
<jsp:include page="header.jsp"/>
<div class="container">
    <h2>最近播放</h2>
    <div id="history-list"></div>
</div>

<script>

    $.get('HistoryListServlet', function (data) {
        let html = '';
        data.forEach(h => {
            html += `
                <div class="music-item" onclick="player.play(${JSON.stringify(h.music)})">
                    <img src="${h.music.coverPath || 'images/default.jpg'}" width="50">
                    <span>${h.music.title} - ${h.music.artist}</span>
                    <small>${h.playTime}</small>
                </div>`;
        });
        $('#history-list').html(html);
    });
</script>
</body>
</html>