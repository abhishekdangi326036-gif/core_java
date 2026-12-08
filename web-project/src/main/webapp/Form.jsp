
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<div align="center">

		<form action = "GetForm.jsp">

			<table>

				<tr>

					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="enter your first name"></td>

				</tr>

				<tr>
					<th>Last Name</th>

					<td><input type="text" name="lastName" value=""
						placeholder="enter your last name"></td>
				</tr>

				<tr>

					<th>Login</th>

					<td><input type="email" name="login" value=""
						placeholder="enter your email"></td>

				</tr>

				<tr>

					<th>Password</th>

					<td><input type="password" name="password" value=""
						placeholder="enter your password"></td>
				</tr>

				<tr>

					<th>DOB</th>

					<td><input type="date" name="dob" value=""></td>

				</tr>

				<tr>

					<th>Gender</th>

					<td><select name="gender">
							<option value="">-----select-----</option>
							<option value="Male">Male</option>
							<option value="Female">Female</option>
							<option value="Other">Other</option>
					</select></td>

				</tr>


				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="save">
					</td>
				</tr>

			</table>

		</form>

	</div>


</body>
</html>