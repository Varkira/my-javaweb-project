<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>我的歌单 - MusicHub</title>
    <link rel="stylesheet" href="css/style.css">
    <script src="js/jquery-3.7.1.min.js"></script>
</head>
<body>
<jsp:include page="header.jsp"/>
<div class="container">
    <h2>我的歌单</h2>
    <button onclick="showCreate()">创建歌单</button>
    <div id="playlist-list"></div>
</div>

<div id="createModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="$('#createModal').hide()">×</span>
        <h3>创建歌单</h3>
        <input type="text" id="playlistName" placeholder="歌单名称">
        <label><input type="checkbox" id="isPublic"> 公开</label>
        <button onclick="createPlaylist()">创建</button>
    </div>
</div>

<script>
    function loadPlaylists() {
        $.get('PlaylistListServlet', function (data) {
            let html = '';
            data.forEach(p => {
                html += `
                    <div class="playlist-item">
                        <h3>${p.name} ${p.isPublic ? '(公开)' : ''}</h3>
                        <button onclick="viewPlaylist(${p.id})">查看</button>
                        <button onclick="deletePlaylist(${p.id})">删除</button>
                    </div>`;
            });
            $('#playlist-list').html(html);
        });
    }

    function showCreate() {
        $('#createModal').show();
    }

    function createPlaylist() {
        const name = $('#playlistName').val();
        const isPublic = $('#isPublic').is(':checked');
        $.post('PlaylistServlet', {action: 'create', name, isPublic}, function () {
            $('#createModal').hide();
            loadPlaylists();
        });
    }

    loadPlaylists();
</script>
</body>
</html>