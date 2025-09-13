<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Songs</title>
    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
    <style>
        body {
            background: linear-gradient(135deg, #ff6a00 0%, #ee0979 100%);
            min-height: 100vh;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .song-card {
            transition: transform 0.2s ease-in-out, box-shadow 0.2s;
            border-radius: 15px;
            background: #fff;
        }
        .song-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.25);
        }
        h2.text-primary {
            color: #fff !important;
            font-weight: bold;
        }
        .navbar-box {
            background: rgba(0,0,0,0.5);
            padding: 15px;
            border-radius: 10px;
            color: #fff;
        }
        .card-title {
            color: #ee0979;
            font-weight: 600;
        }
        .btn-outline-success {
            border-radius: 20px;
        }
        .btn-outline-primary {
            border-radius: 20px;
        }
        .footer-links a {
            border-radius: 25px;
            font-weight: 600;
        }
    </style>
</head>
<body>

<div class="container py-4">

    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-4 navbar-box shadow">
        <h2><i class="fa-solid fa-music me-2"></i> All Songs</h2>
        <div>
            <span class="me-3">Welcome, <strong>${username}</strong> | 
                Role: <span class="badge bg-warning text-dark">${role}</span>
            </span>
            <a href="/auth/logout" class="btn btn-sm btn-danger">
                <i class="fa-solid fa-right-from-bracket"></i> Logout
            </a>
        </div>
    </div>

    <!-- Songs List -->
    <div class="row">
        <c:forEach var="s" items="${songs}">
            <div class="col-md-4 mb-4">
                <div class="card song-card h-100 shadow-sm">
                    <div class="card-body text-center">
                        <h5 class="card-title"><i class="fa-solid fa-music me-2"></i>${s.title}</h5>
                        <p class="card-text mb-1"><strong>🎤 Artist:</strong> ${s.artist}</p>
                        <p class="card-text mb-1"><strong>💿 Album:</strong> ${s.album}</p>
                        <p class="card-text text-muted"><small>ID: ${s.id}</small></p>
                    </div>
                    <div class="card-footer text-center bg-light">
                        <a href="#" class="btn btn-sm btn-outline-success me-2">
                            ▶ Play
                        </a>
                        <a href="#" class="btn btn-sm btn-outline-primary">
                            ➕ Add to Playlist
                        </a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>

    <!-- Footer Links -->
    <div class="text-center mt-4 footer-links">
        <a href="/myplaylist" class="btn btn-light me-2">
            🎶 My Playlist
        </a>
        <a href="/notifications" class="btn btn-dark">
            🔔 Notifications
        </a>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
