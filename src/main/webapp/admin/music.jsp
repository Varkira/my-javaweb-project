<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>音乐管理 - 后台</title>
    <link rel="stylesheet" href="../css/style.css">
    <script src="../js/jquery-3.7.1.min.js"></script>
</head>
<body>
<jsp:include page="admin-header.jsp"/>
<div class="container">
    <h2>音乐管理</h2>
    <button onclick="$('#uploadForm').toggle()">上传音乐</button>

    <form id="uploadForm" style="display:none;" enctype="multipart/form-data" action="../UploadMusicServlet" method="post">
        <input type="text" name="title" placeholder="歌名" required>
        <input type="text" name="artist" placeholder="歌手">
        <input type="text" name="album" placeholder="专辑">
        <input type="file" name="musicFile" accept=".mp3" placeholder="上传音乐" required>
        <input type="file" name="lyricFile" accept=".lrc" placeholder="上传歌词">
        <input type="file" name="coverFile" accept="image/*" placeholder="上传图片">
        <button type="submit">上传</button>
    </form>

    <div id="music-admin-list"></div>
</div>

<script>

    $.get('../MusicListServlet', function (data) {
        let html = '';
        data.forEach(m => {
            html += `
                <div class="admin-item">
                    <span>${m.title} - ${m.artist}</span>
                    <button onclick="deleteMusic(${m.id})">删除</button>
                </div>`;
        });
        $('#music-admin-list').html(html);
    });

    function deleteMusic(id) {
        if (confirm('确定删除？')) {
            $.post('../AdminMusicServlet', {action: 'delete', id}, function () {
                location.reload();
            });
        }
    }
</script>
</body>
</html>