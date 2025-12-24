<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
<title>Students List</title>
<link rel="stylesheet" href="<c:url value='/css/form.css'/>">
</head>

<body>

<div class="table-card">
    
    <h1>All Students</h1>

    <table border="1" style="width: 100%;">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Marks</th>
            <th>Delete</th>
            <th>Update</th>
        </tr>

        <c:forEach var="s" items="${list}">
        <tr>
            <td>${s.id}</td>
            <td>${s.name}</td>
            <td>${s.marks}</td>

            <td><a href="delete/${s.id}" class="btn delete">Delete</a></td>
            <td><a href="edit/${s.id}" class="btn update">Update</a></td>
        </tr>
        </c:forEach>

    </table>

</div>

</body>
</html>
