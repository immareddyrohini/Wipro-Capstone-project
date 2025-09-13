<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Playlists</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <style>
        body {
            background: linear-gradient(135deg, #fdfbfb 0%, #ebedee 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            color: #333;
        }
        .playlist-container {
            background: #ffffff;
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 6px 15px rgba(0,0,0,0.1);
        }
        h2 {
            font-weight: bold;
            color: #0077b6;
        }
        table {
            border-radius: 10px;
            overflow: hidden;
        }
        thead {
            background: #90e0ef;
            color: #023e8a;
            font-size: 1.1rem;
        }
        tbody tr {
            background: #ffffff;
            transition: background 0.2s, transform 0.2s;
        }
        tbody tr:nth-child(even) {
            background: #f8f9fa;
        }
        tbody tr:hover {
            background: #caf0f8;
            transform: scale(1.01);
        }
        td {
            vertical-align: middle;
            font-size: 1.05rem;
        }
        .footer-links {
            margin-top: 20px;
            text-align: center;
        }
        .footer-links a {
            border-radius: 25px;
            margin: 0 8px;
            font-weight: 600;
        }
    </style>
</head>
<body class="d-flex justify-content-center align-items-center p-4">

    <div class="container playlist-container">
        <h2 class="mb-4 text-center">
            <i class="fa-solid fa-music me-2 text-primary"></i> All Playlists
        </h2>

        <table class="table table-bordered text-center">
            <thead>
                <tr>
                    <th><i class="fa-solid fa-music"></i> Name</th>
                    <th><i class="fa-solid fa-align-left"></i> Description</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="playlist" items="${playlist}">
                    <tr>
                        <td><i class="fa-solid fa-headphones me-2 text-info"></i>${playlist.name}</td>
                        <td>${playlist.description}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        
        <div class="footer-links">
            <a href="/songs" class="btn btn-info text-white">🎵 Back to Songs</a>
            <a href="/notifications" class="btn btn-primary">🔔 Notifications</a>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
