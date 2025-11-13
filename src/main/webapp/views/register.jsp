<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng ký tài khoản</title>
    <style>
        body { font-family: sans-serif; display: grid; place-items: center; min-height: 90vh; }
        form { border: 1px solid #ccc; padding: 20px; border-radius: 8px; }
        div { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input { width: 300px; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 15px; background-color: #007bff; color: white; border: none; cursor: pointer; }
        .error { color: red; border: 1px solid red; padding: 10px; border-radius: 5px; }
    </style>
</head>
<body>

    <form action="register" method="post" accept-charset="UTF-8">
        <h2>Đăng Ký Thành Viên</h2>

        <%-- 
          Đoạn này dùng để kiểm tra và hiển thị thông báo lỗi 
          (biến "alertError" mà bạn set trong RegisterController)
        --%>
        <%
            String error = (String) request.getAttribute("alertError");
            if (error != null) {
        %>
            <div class="error">
                <%= error %>
            </div>
        <%
            }
        %>

        <div>
            <label for="username">Tên đăng nhập:</label>
            <input type="text" id="username" name="username" required>
        </div>
        <div>
            <label for="password">Mật khẩu:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <div>
            <label for="fullname">Họ và tên:</label>
            <input type="text" id="fullname" name="fullname" required>
        </div>
        <div>
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>
        </div>
        <div>
            <label for="phone">Số điện thoại:</label>
            <input type="text" id="phone" name="phone" required>
        </div>
        <div>
            <button type="submit">Đăng ký</button>
        </div>
    </form>

</body>
</html>