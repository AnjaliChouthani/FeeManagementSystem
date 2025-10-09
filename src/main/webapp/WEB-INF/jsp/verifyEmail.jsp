<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password - Fee Management System</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f0f2f5;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .container {
            display: flex;
            width: 90%;
            max-width: 1000px;
            height: 600px;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            overflow: hidden;
        }

        .left-section {
            flex: 1;
            padding: 40px;
            background-color: #ffffff;
            display: flex;
            flex-direction: column;
            justify-content: center;
            gap: 30px;
        }

        .left-section h2 {
            margin: 0 0 10px 0;
            color: #333;
        }

        .input-group {
            display: flex;
            flex-direction: column;
            gap: 8px;
        }

        label {
            font-weight: 600;
            font-size: 14px;
            color: #444;
        }

        input[type="email"],
        input[type="text"] {
            padding: 12px 14px;
            border: 1.5px solid #ccc;
            border-radius: 6px;
            font-size: 15px;
            transition: border-color 0.3s ease;
        }

        input[type="email"]:focus,
        input[type="text"]:focus {
            border-color: #007bff;
            outline: none;
            box-shadow: 0 0 5px rgba(0,123,255,0.2);
        }

        .btn-send-email {
            padding: 8px 14px;
            font-size: 14px;
            color: white;
            background-color: #007bff;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            width: fit-content;
        }

        .btn-send-email:hover {
            background-color: #0056b3;
        }

        .btn-verify-otp {
            padding: 10px 16px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 6px;
            font-weight: 600;
            font-size: 16px;
            cursor: pointer;
            width: fit-content;
        }

        .btn-verify-otp:hover {
            background-color: #1e7e34;
        }

        .right-section {
            flex: 1;
            background: linear-gradient(135deg, #007bff, #6610f2);
            color: white;
            display: flex;
            flex-direction: column;
            justify-content: center;
            padding: 40px;
        }

        .right-section h1 {
            font-size: 32px;
            margin-bottom: 20px;
        }

        .right-section p {
            font-size: 16px;
            line-height: 1.6;
            opacity: 0.9;
        }

        @media (max-width: 768px) {
            .container {
                flex-direction: column;
                height: auto;
            }
            .right-section {
                padding: 30px 20px;
                text-align: center;
            }
        }
		
		.reset-password-link {
		    display: inline-block;
		    margin-top: 20px;
		    padding: 12px 24px;
		    background-color: #007bff;
		    color: white;
		    font-weight: 600;
		    text-decoration: none;
		    border-radius: 6px;
		    cursor: pointer;
		    transition: background-color 0.3s ease;
		    font-size: 16px;
		}

		.reset-password-link:hover {
		    background-color: #0056b3;
		    text-decoration: none;
		}

    </style>
</head>
<body>

<div class="container">
    <!-- Left Section: Form -->
    <div class="left-section">
        <h2>Forgot Password</h2>
        <form id="forgotPasswordForm" onsubmit="return false;">

            <div class="input-group">
                <label for="email">Registered Email</label>
                <input type="email" id="email" name="email" placeholder="you@example.com" required />
                <button type="button" onclick="genOtp(event)" class="btn-send-email">Send OTP</button>
            </div>

            <div class="input-group">
                <label for="otp">Enter OTP</label>
                <input type="text" id="otp" name="otp" placeholder="Enter the OTP" required />
                <button type="button" onclick="verifyOtp(event)" class="btn-verify-otp">Verify OTP</button>
            </div>
        </form>
		<a href="/forgot-password" class="reset-password-link">Next</a>
    </div>

    <!-- Right Section: Info -->
    <div class="right-section">
        <h1>Fee Management System</h1>
        <p>
            Manage student fees, payments, and records with ease.<br/>
            Secure login & password recovery built for schools and institutes.<br/><br/>
            Forgot your password? Enter your email to get an OTP and reset it quickly.
        </p>
    </div>
</div>
	<script>
	//sent email 
	
	function genOtp(event){
		event.preventDefault();
		
		const emailId=document.getElementById('email').value.trim();
		
		if(!emailId){
			alert("pls enter valid email ");
			return;
		}
		const params=new URLSearchParams();
		params.append('email',emailId);
		
		const start = performance.now();
		console.log(start);
		fetch("/otp-controller/create-otp",{
			method:"POST",
			headers:{"Content-Type": "application/x-www-form-urlencoded"},
			body: params.toString()
		})
		.then(response=>{
			console.log(response+" response");
			if(!response.ok){
			throw new Error("failed to sent otp ");
			}
			return response.text();
		})
		.then(data=>{
			if(data.error){
				alert(data.message);
				return;
				
			}
			alert("sent otp successfully ");
			const end = performance.now();
			console.log(end);
			    console.log(`Time taken: ${end - start} milliseconds`);
		})
		.catch(error=>{
			alert(error.message);
		})
	}
	
	
	function verifyOtp(event){
		event.preventDefault();
		
		
		const otp=document.getElementById('otp').value.trim();
		const email=document.getElementById('email').value.trim();
		
		if(!otp|| !email){
			alert("invalid crendential");
			return;
		}
		const params=new URLSearchParams();
	    params.append('email',email);
		params.append('otp',otp);
		
		
		fetch("/otp-controller/verify-otp",{
			method:"POST",
			headers:{'Content-Type': "application/x-www-form-urlencoded"},
			body:params.toString()
		})
		.then(response=>{
			if(!response.ok){
				alert("invalid otp  or expired otp ");
				throw new Error("OTP verification failed");
				
			}
			return  response.text();
		})
		.then(data=>{
					if(data.error){
						alert(data.message);
						return;	
					}
					alert("verified otp successfully ");
				})
				.catch(error=>{
					alert(error.message);
				})
	}
	
	</script>
</body>
</html>
