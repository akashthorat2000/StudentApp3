<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
<title>Add Student</title>
<link rel="stylesheet" href="<c:url value='/css/form.css'/>">
</head>

<body>

<div class="card">
    <h1>Add Student</h1>

    <form:form action="save" method="post" modelAttribute="stud">

        <form:input path="id" placeholder="Enter ID"/>
        <form:input path="name" placeholder="Enter Name"/>
        <form:input path="marks" placeholder="Enter Marks"/>

        <input type="submit" value="SAVE"/>

    </form:form>
</div>

</body>
</html>
