<%-- 
    Document   : index
    Created on : 07 29, 25, 4:12:33 PM
    Author     : WINDOWS 11
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
        <link rel="stylesheet" href="styles.css" />
    </head>
    <body class="auth-page">
    <main class="auth-container">
        <div class="auth-card">
            <div class="auth-header">
                <h1>Sign in</h1>
                <p>Access your account</p>
            </div>
            
            <form action="LoginServlet" method="post" class="auth-form">
                <input type="text" name="username" placeholder="Username" class="input-field" required>
                <input type="password" name="password" placeholder="Password" class="input-field" required>
                <button type="submit" class="btn-primary">Sign in</button>
            </form>
        </div>
    </main>
</body>
</html>