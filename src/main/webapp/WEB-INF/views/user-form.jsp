<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Page</title>
</head>
<body bgcolor="lightpink">
	<div align="center">
	<font color="green">${SUCCESS}</font>
	<font color="red">${FAIL}</font>
	<marquee>Welcome to bikkadIt</marquee>
    <h1>User Management</h1>
	
	<form:form action="saveUser?userId=${user.userId}" modelAttribute="user"  method="POST">
		<div align="center">
		<table>
			<tr>
				<td>UserName</td>
				<td><form:input path="userName"/></td>
			</tr>
			
							
				
			
		
						<tr>
										<td>UserEmail</td>
										<td><form:input path="userEmail"/></td>
									</tr>
									
												
												<tr>
																									<td>UserContact</td>
																									<td><form:input path="userPhone"/></td>
																								</tr>
																								<tr>
																																					
																																					<td><input type="submit" value="save"/></td>
																																				</tr>
		</table>
		<a href="viewAlluser">View All Users</a>
		</div>
		</form:form>
    
</body>
</html>