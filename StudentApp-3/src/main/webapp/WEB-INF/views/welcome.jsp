<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Management System</title>
<link rel="stylesheet" href="<c:url value='/css/welcome.css'/>">
</head>
<body>

<nav class="navbar">
    <div class="logo">StudentApp</div>
    <ul>
        <li><a href="students/add">Add Student</a></li>
        <li><a href="students/show">Show Students</a></li>
    </ul>
</nav>

<section class="hero">
    <h1 class="title">Welcome to Student Management System</h1>
    <p class="subtitle">Manage Students with Beautiful Animated UI ✨</p>

    <div class="btn-box">
        <a href="students/add" class="btn">Add Student</a>
        <a href="students/show" class="btn">Show Students</a>
    </div>
</section>

</body>
</html>
