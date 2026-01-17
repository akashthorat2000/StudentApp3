<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
	
	
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<c:url value='/css/form.css'/>">

</head>
<body>
	<div class="card">
    
	FirstName : ${stud.firstName } <br>
	LastName : ${stud.lastName } <br>
	Gender : ${stud.gender } <br>
	<br>

	Courses:
<c:forEach var="course" items="${stud.courses}" varStatus="loop">
    ${course}<c:if test="${!loop.last}">, </c:if>
</c:forEach>

	<br><br>
	YearOfPassing: ${stud.yearOfPassing} <br>
	
</div>
</body>
</html>