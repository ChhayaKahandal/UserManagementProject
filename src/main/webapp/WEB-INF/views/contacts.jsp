<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>View All Users</title>
	<script>
		function confirmDelete()
		{
			return confirm("Are you sure You want to delete the user...?")
		}
	</script>
</head>
<body bgcolor="lightblue" >
  <Marquee><h1>Welcome To BikkadIt</h1></Marquee>
   <div align="center">
    <table border="0.5">
		<tr>
			<th>UserName</th>
			<th>UserEmail</th>
			<th>UserContact</th>
		</tr>
		
		<tbody>
			<c:forEach items="${contact}" var="cot">
              <tr>
				<td>${cot.userName}</td>
				<td>${cot.userEmail}</td>
				<td>${cot.userPhone}</td>
				<td><a href="edit?userId=${cot.userId}">Edit</a></td>
				<td><a href="delete?userid=${cot.userId}" onclick="return confirmDelete()">Delete</a></td>
			  </tr>				
			</c:forEach>
				
		</tbody>
	</table>
  </div>
</body>
</html>