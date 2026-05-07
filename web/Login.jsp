<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng nhập hệ thống thư viện</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        /* Background toàn trang */
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background-image: url('<%= request.getContextPath() %>/images/thuvien.jpg');
            background-size: cover;          
            background-position: center center;
            background-repeat: no-repeat;
            background-attachment: fixed;    
            min-height: 100vh;
        }

        .bg-overlay {
            position: fixed;
            inset: 0; /* top:0; right:0; bottom:0; left:0; */
            background: rgba(0,0,0,0.35);
            z-index: 0;
        }

        /* container chính nằm trên overlay */
        .login-container {
            position: relative;
            z-index: 1;
            background-color: rgba(255,255,255,0.85); /* hơi mờ để thấy nền */
            /* backdrop-filter làm mờ nền phía sau (nếu trình duyệt hỗ trợ) */
            -webkit-backdrop-filter: blur(6px);
            backdrop-filter: blur(6px);
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 8px 24px rgba(0,0,0,0.25);
            width: 320px;
            text-align: center;

            /* căn giữa theo cả ngang và dọc */
            display: flex;
            flex-direction: column;
            gap: 8px;
        }

        /* wrapper để căn giữa theo viewport */
        .center-wrap {
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        input[type=text], input[type=password] {
            width: 100%;
            padding: 10px;
            margin: 4px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
        }
        button {
            width: 100%;
            padding: 10px;
            background-color: #007bff;
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 5px;
            margin-top: 10px;
            cursor: pointer;
        }
        button:hover { background-color: #0056b3; }

        .register-btn {
            background-color: #28a745;
        }
        .register-btn:hover { background-color: #1e7e34; }

        hr { width: 90%; border: none; border-top: 1px solid rgba(0,0,0,0.1); margin: 12px auto; }
        h2 { margin: 0 0 8px 0; color: #111; }
        @media (max-width: 420px) {
            .login-container { width: 100%; padding: 18px; border-radius: 8px; }
        }
    </style>
</head>
<body>

<div class="bg-overlay" aria-hidden="true"></div>

<div class="center-wrap">
    <div class="login-container" role="main" aria-labelledby="loginTitle">
        <h2 id="loginTitle">Đăng nhập thư viện</h2>

        <form action="login" method="post">
            <input type="text" name="username" placeholder="Tên đăng nhập" required><br>
            <input type="password" name="password" placeholder="Mật khẩu" required><br>
            <button type="submit">Đăng nhập</button>
        </form>

        <hr>

        <form action="RegistrationView.jsp" method="get">
            <button type="submit" class="register-btn">Đăng ký thẻ bạn đọc</button>
        </form>
    </div>
</div>

</body>
</html>
