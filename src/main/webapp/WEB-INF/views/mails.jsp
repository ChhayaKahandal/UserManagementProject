<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<html>
<head>
    
</head>
<body bgcolor="Lightblue">
    <marquee><h3>Welcome to email page</h3></marquee>
	<form:form action="email" modelAttribute="mail" method="POST">
		<div align="center">
		<table>
			<tr>
				<td>TO</td>
				<td><form:input path="to"/></td>	
			</tr>
			
			
			<tr>
							<td>FROM</td>
							<td><form:input path="from"/></td>	
						</tr>
						
						<tr>
										<td>SUBJECT</td>
										<td><form:input path="subject"/></td>	
									</tr>
									
									<tr>
													<td>Your Message</td>
													<td><form:input path="text"/></td>	
												</tr>	
												
												
												
												
												
												
												
												<tr>
																
																<td><input type="submit" value="send"/></td>	
															</tr>			
			</table>
			</div>
	</form:form>
</body>
</html>