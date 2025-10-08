
 <%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body, html {
            margin: 0;
            padding: 0;
            height: 100%;
            font-family: Arial, sans-serif;
            background-color: #f3f3f3;
        }

        .container {
            display: flex;
            height: 100vh;
            width: 100vw;
        }

        .left-section {
            flex: 1;
            display: flex;
            justify-content: center;
            align-items: center;
            background-color: #ffffff;
            padding: 40px;
            box-shadow: 2px 0 8px rgba(0, 0, 0, 0.05);
        }

        .login-box {
            width: 100%;
            max-width: 350px;
        }

        .login-box h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        .login-box label {
            font-weight: bold;
            margin-bottom: 5px;
            display: block;
        }

        .login-box input[type="text"],
        .login-box input[type="password"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        .login-box button {
            width: 100%;
            padding: 10px;
            background-color: #4CAF50;
            border: none;
            color: white;
            border-radius: 4px;
            font-weight: bold;
            cursor: pointer;
        }

        .login-box button:hover {
            background-color: #45a049;
        }

        .right-section {
            flex: 1;
            background: linear-gradient(135deg, #667eea, #764ba2);
            color: white;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 40px;
        }

        .right-content {
            max-width: 400px;
            text-align: center;
        }

        .right-content h1 {
            font-size: 32px;
            margin-bottom: 20px;
        }

        .right-content p {
            font-size: 16px;
            line-height: 1.6;
            opacity: 0.9;
        }

		.forgotPass {
		    display: block;
		    width: 100%;
		    padding: 10px;
		    margin-top: 10px;
		    background-color: #2196F3;
		    color: white;
		    text-align: center;
		    border-radius: 4px;
		    text-decoration: none;
		    font-weight: bold;
		}

		.forgotPass:hover {
		    background-color: #1976D2;
		}
        /* Responsive */
        @media (max-width: 768px) {
            .container {
                flex-direction: column;
            }

            .left-section, .right-section {
                flex: unset;
                height: 50vh;
                width: 100%;
                box-shadow: none;
            }
        }
    </style>
</head>
<body>

<div class="container">
   
    <div class="left-section">
        <div class="login-box">
            <h2>Login</h2>
            
            <c:if test="${not empty error}">
                <div style="color: red; margin-bottom: 10px;">${error}</div>
            </c:if>
            
            <form id="formLogin" onsubmit="genToken(event)">
                <label for="username">Username:</label>
                <input type="text" id="username" name="username" required>

                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required>

                <button type="submit">Login</button>
				<a href="/forgot-password" class="forgotPass" target="_blank">Forgot Password ? </a>
            </form>
        </div>
    </div>

  
    <div class="right-section">
        <div class="right-content">
            <h1>Welcome to Fee Management System</h1>
            <p>Manage student fees efficiently and securely. Track payments, send notifications, and keep your institution’s financial records organized in one place.</p>
            <p>New user? Register easily to get started.</p>
        </div>
    </div>
</div>

<script>
	
	function genToken(event){
		event.preventDefault();
		const username=document.getElementById('username').value.trim();
		const password=document.getElementById('password').value.trim();
		if(!username|| !password){
			alert("enter both username & password ");
			return;
		}
		const params=new URLSearchParams();
		params.append('username',username);
		params.append('password',password);
		fetch('/auth/generated-token',{
			method:'POST',
			headers:{'Content-Type': 'application/x-www-form-urlencoded'},
			body:params
		}).
		then(response=>{
			if(!response.ok){
				throw new Error("invalid username & password ");	;
			}
			return response.json();
		}).
		then(data=>{
			if(data.error){
				alert(data.message);
				return;
			}
			sessionStorage.setItem('jwt',data.meta.Token)
			alert("login successfully");
		})
		.catch(error=>{
			alert(error.message)
		});
	}
	</script>
</body>
</html>

