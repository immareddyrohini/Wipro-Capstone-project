<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
 <title>Register</title>
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
 rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
 <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
</head>

<body class="bg-gradient">

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">
    <div class="col-md-6 col-sm-8 col-12">
    
        <div class="form-body shadow-lg">
            <h3 class="text-center mb-4 text-light">
                <i class="fa-solid fa-music me-2"></i> Welcome to Music Library
            </h3>
            
            <form action="/auth/register" method="post">
                <div class="mb-3 text-start">
                    <label for="username" class="form-label text-light">Username:</label>
                    <input type="text" name="username" id="username" class="form-control" required>
                </div>

                <div class="mb-3 text-start">
                    <label for="password" class="form-label text-light">Password:</label>
                    <input type="password" name="password" id="password" class="form-control" required>
                </div>

                <div class="mb-3 text-start">
                    <label for="email" class="form-label text-light">Email:</label>
                    <input type="email" name="email" id="email" class="form-control" required>
                </div>

                <div class="mb-3 text-start">
                    <label for="phonenumber" class="form-label text-light">Mobile Number:</label>
                    <input type="number" name="phonenumber" id="phonenumber" class="form-control" required>
                </div>

                <div class="mb-3 d-flex justify-content-center">
                    <button type="submit" class="btn btn-warning w-100 fw-bold">
                        <i class="fa-solid fa-user-plus me-2"></i> Register
                    </button>
                </div>
            </form>
            
            <div class="text-center mt-3">
                <a href="/auth/login" class="text-light fw-semibold">
                    Already Registered? <i class="fa-solid fa-right-to-bracket"></i> Login
                </a>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
 integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>

<style>
    body.bg-gradient {
        background: linear-gradient(135deg, #6a11cb 0%, #2575fc 100%);
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }
    .form-body {
        border-radius: 15px;
        padding: 30px;
        background: rgba(0,0,0,0.6);
    }
    .form-control {
        border-radius: 10px;
    }
    .btn-warning {
        border-radius: 10px;
        font-size: 1.1rem;
    }
    h3 i {
        color: #ffdd57;
    }
</style>
