<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            /* Soft gradient background */
            background: linear-gradient(135deg, #20c997, #0dcaf0);
            min-height: 100vh;
        }

        .card {
            border-radius: 1rem;
            background-color: #ffffff;
        }

        .btn-custom {
            background-color: #20c997;  /* teal */
            border: none;
        }
        .btn-custom:hover {
            background-color: #17a589; /* darker teal */
        }

        a {
            color: #20c997;
            text-decoration: none;
        }
        a:hover {
            text-decoration: underline;
            color: #138f75;
        }
    </style>
</head>
<body class="d-flex align-items-center justify-content-center">

    <div class="card shadow-lg p-4" style="width: 28rem;">
        <h2 class="text-center mb-4 text-teal">User Login</h2>

        <c:if test="${param.error == 'true'}">
            <div class="alert alert-danger text-center">Invalid username or password.</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/auth/login" method="post">
            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" name="username" class="form-control" required/>
            </div>
            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" required/>
            </div>
            <div class="d-grid">
                <button type="submit" class="btn btn-custom text-white">Login</button>
            </div>
        </form>

        <p class="mt-3 text-center">
            Don't have an account?
            <a href="${pageContext.request.contextPath}/auth/register">Register here</a>
        </p>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
