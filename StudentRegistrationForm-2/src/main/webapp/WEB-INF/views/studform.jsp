
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<c:url value='/css/form.css'/>">

</head>
<body>
<form:form action="save" method="post" modelAttribute="stud">

<div class="card">

    <form:label path="firstName">First Name:</form:label>
    <form:input path="firstName"/>

    <form:label path="lastName">Last Name:</form:label>
    <form:input path="lastName"/>

    <form:label path="gender">Gender:</form:label>
    <form:radiobutton path="gender" value="Male"/> Male
    <form:radiobutton path="gender" value="Female"/> Female <br><br>

    <form:label path="courses">Courses:</form:label>
    <form:checkbox path="courses" value="JAVA"/> JAVA <br>
    <form:checkbox path="courses" value="CPP"/> CPP <br>
    <form:checkbox path="courses" value="C#"/> C# <br>
    <form:checkbox path="courses" value="GD"/> GD <br><br>

    <form:label path="yearOfPassing">Year Of Passing:</form:label>
    <form:select path="yearOfPassing">
        <form:option value="2006">2006</form:option>
        <form:option value="2007">2007</form:option>
        <form:option value="2008">2008</form:option>
        <form:option value="2009">2009</form:option>
    </form:select>

    <input type="submit" value="REGISTER">

</div>

</form:form>




</body>
</html>
