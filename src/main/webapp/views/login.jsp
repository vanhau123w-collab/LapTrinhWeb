<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng nhập</title>
</head>
<body>
    <h2>Đăng nhập</h2>
    
    <p style="color: red;">${alert}</p>

    <form action="login" method="POST">
        Tài khoản: 
        <input type="text" name="username" /> <br/><br/>
        
        Mật khẩu: 
        <input type="password" name="password" /> <br/><br/>
        
        Ghi nhớ tôi: 
        <input type="checkbox" name="remember" /> <br/><br/>
        
        <input type="submit" value="Đăng nhập" />
    </form>
</body>
</html>