<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reset Password - Fee Management System</title>
	<style>
	body {
	    margin: 0;
	    padding: 0;
	    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
	    background-color: #f7f9fc;
	    height: 100vh;
	    display: flex;
	    align-items: center;
	    justify-content: center;
	}

	.container {
	    background-color: #fff;
	    border-radius: 12px;
	    box-shadow: 0 12px 24px rgba(0, 0, 0, 0.15);
	    padding: 40px 50px;
	    max-width: 450px;
	    width: 100%;
	}

	.left-section h2 {
	    margin-bottom: 30px;
	    color: #333;
	    font-weight: 700;
	    text-align: center;
	}

	.input-group {
	    display: flex;
	    flex-direction: column;
	    margin-bottom: 20px;
	}

	.input-group label {
	    font-weight: 600;
	    margin-bottom: 8px;
	    color: #555;
	}

	input[type="password"] {
	    padding: 12px 15px;
	    border: 1.5px solid #ccc;
	    border-radius: 8px;
	    font-size: 16px;
	    transition: border-color 0.3s ease;
	}

	input[type="password"]:focus {
	    border-color: #007bff;
	    outline: none;
	    box-shadow: 0 0 8px rgba(0, 123, 255, 0.3);
	}
	input[type="email"] {
	    padding: 12px 15px;
	    border: 1.5px solid #ccc;
	    border-radius: 8px;
	    font-size: 16px;
	    transition: border-color 0.3s ease;
	}

	input[type="email"]:focus {
	    border-color: #007bff;
	    outline: none;
	    box-shadow: 0 0 8px rgba(0, 123, 255, 0.3);
	}

	.btn-reset-password {
	    width: 100%;
	    padding: 14px 0;
	    font-size: 18px;
	    font-weight: 700;
	    color: white;
	    background-color: #007bff;
	    border: none;
	    border-radius: 8px;
	    cursor: pointer;
	    transition: background-color 0.3s ease;
	    margin-top: 10px;
	}

	.btn-reset-password:hover {
	    background-color: #0056b3;
	}
	</style>

</head>
<body>

<div class="container">
    <div class="left-section">
        <h2>Reset Password</h2>
        <form id="resetPasswordForm">
			<div class="input-group">
			<label for="email"> Email </label>
            <input type="email" id="email" name="email"  />
			</div>
            <div class="input-group">
                <label for="newPassword">New Password</label>
                <input type="password" id="newPassword" name="newPassword" required />
            </div>
            <div class="input-group">
                <label for="confirmPassword">Confirm Password</label>
                <input type="password" id="confirmPassword" name="confirmPassword" required />
            </div>
            <button type="button" onclick="forgotPassEvent(event)" class="btn-reset-password">Reset Password</button>
        </form>
    </div>
</div>

<script>
	function forgotPassEvent(event){
		event.preventDefault();
		const emailId=document.getElementById('email').value.trim();
		const createPassword=document.getElementById('newPassword').value.trim();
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
