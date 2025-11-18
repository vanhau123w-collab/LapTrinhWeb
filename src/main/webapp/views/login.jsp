<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang Đăng Nhập</title>
</head>
<body>

	<h1>TRANG ĐĂNG NHẬP</h1>

	<form action="${pageContext.request.contextPath}/login" method="post">
		Username: <input type="text" name="username" /> <br /> Password: <input
			type="password" name="password" /> <br /> Remember me: <input
			type="checkbox" name="remember" /> <br /> <input type="submit"
			value="Login" />
	</form>

	<p style="color: red;">${alert}</p>
	<a href="${pageContext.request.contextPath}/forgot-password">Quên
		mật khẩu?</a>
</body>
</html>