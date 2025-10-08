
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Create Password</title>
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
            justify-content: center;
            align-items: center;
            height: 100vh;
            padding: 20px;
        }

        .form-box {
            background-color: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 100%;
            max-width: 400px;
        }

        .form-box h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        .form-box label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            color: #555;
        }

        .form-box input[type="email"],
        .form-box input[type="password"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        .form-box button {
            width: 100%;
            padding: 10px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            font-weight: bold;
            cursor: pointer;
        }

        .form-box button:hover {
            background-color: #45a049;
        }

        /* Responsive tweaks */
        @media (max-width: 480px) {
            .form-box {
                padding: 20px;
            }
        }
    </style>
</head>
<body>

<div class="container">
    <div class="form-box">
        <h2>Create Password</h2>
        <form id="ForgotPass" onsubmit="forgotPassEvent(event)">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="password">New Password:</label>
            <input type="password" id="password" name="password" required>

            <label for="confirmPassword">Confirm Password:</label>
            <input type="password" id="confirmPassword" name="confirmPassword" required>

            <button type="submit">Submit</button>
        </form>
    </div>
</div>


<script>
	
	     
	
	function forgotPassEvent(event){
		event.preventDefault();
		
		
		const emailId=document.getElementById('email').value.trim();
		const createPassword=document.getElementById('password').value.trim();
		const confirmPass=document.getElementById('confirmPassword').value.trim();
		
		if(!emailId|| !createPassword || !confirmPass){
					alert("enter the crendential valid ");
					return;
				}
				
				if(createPassword!==confirmPass){
					alert("password not match");
					return;
				}
				const data={
					"email":emailId,
					"createdPassword":createPassword,
					"confirmPassword":confirmPass
				};
		fetch("/password-controller/createPassword",{
			method: "POST",
			headers:{'Content-Type': "application/json"},
			body:JSON.stringify(data)
			}).
			then(response=>{
			if(!response.ok){
				alert("failed to reset password ");
				throw new Error("Failed to reset password");
			}
			return response.json();
			})
			.then(result=>{
				alert(result.message || "password reset succesfully ");
			})
			.catch(error=>{
				alert(error.message);
			})
	}
	
	
	
	</script>

</body>
</html>
