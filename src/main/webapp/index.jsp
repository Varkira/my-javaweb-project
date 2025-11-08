<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>MusicHub - 在线音乐平台</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/jquery-3.7.1.min.js"></script>
    <script src="js/player.js"></script>
</head>
<body>
<jsp:include page="header.jsp"/>
<div id="header">
    <h1>MusicHub</h1>
    <div id="user-info">
        <span id="username"></span>
        <a href="logout.jsp" >登录</a>
    </div>
</div>

<div id="search">
    <input type="text" id="keyword" placeholder="搜索歌曲、歌手">
    <button onclick="search()">搜索</button>
</div>

<div id="music-list"></div>

<div id="player">
    <audio id="audio" controls></audio>
    <div id="controls">
        <button onclick="player.prev()">上一曲</button>
        <button onclick="player.toggle()">播放/暂停</button>
        <button onclick="player.next()">下一曲</button>
        <input type="range" id="progress" max="100" value="0">
        <input type="range" id="volume" max="100" value="80">
    </div>
    <div id="lyric"></div>
</div>

<script>
    let player = new MusicPlayer();
    function search() {
        $.get('MusicListServlet', {keyword: $('#keyword').val()}, function(data) {
            renderMusicList(data);
        });
    }
    function renderMusicList(list) {
        let html = '';
        list.forEach(m => {
            html += `<div class="music-item" onclick="player.play(${JSON.stringify(m)})">
                    <img src="${m.coverPath || 'images/default.jpg'}" width="50">
                    <span>${m.title} - ${m.artist}</span>
                </div>`;
        });
        $('#music-list').html(html);
    }
    search();
</script>
</body>
</html>