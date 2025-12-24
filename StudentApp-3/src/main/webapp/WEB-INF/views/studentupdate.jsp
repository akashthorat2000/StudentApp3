<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
<title>Update Student</title>
<link rel="stylesheet" href="<c:url value='/css/form.css'/>">
</head>

<body>

<div class="card">
    <h1>Update Student</h1>

    <form:form action="${pageContext.request.contextPath}/students/update"
               method="post" modelAttribute="stud">

        <form:input path="id" placeholder="Student ID"/>
        <form:input path="name" placeholder="New Name"/>
        <form:input path="marks" placeholder="New Marks"/>

        <input type="submit" value="UPDATE"/>

    </form:form>
</div>

</body>
</html>
