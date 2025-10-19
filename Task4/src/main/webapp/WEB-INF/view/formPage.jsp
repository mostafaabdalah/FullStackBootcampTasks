<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/style.css"/>
    <title>User Form </title>
</head>
<body>

<%--
عشان الفورم تبقي في منتصف الصفحة
--%>

<div class="container d-flex justify-content-center align-items-center min-vh-100">
    <div class="form-container shadow p-4 rounded bg-white" style="width: 400px;">
        <h3 class="text-center mb-4">Student Form</h3>




        <%--  <form action="processForm" >
        <input type="text" placeholder="Day" name="day">
        <input type="text" placeholder="Month" name="month">
        <input type="text" placeholder="Year" name="year">

        <input type="submit" class="btn btn-danger">
   </form>--%>

<form:form method="post" action="processForm" modelAttribute="userDataModel">
    <div class="form-group">
         <label for="username">Username</label>
    <form:input path="username" class="form-control" id="username" placeholder="Enter username"/>
    <form:errors path="username" cssClass="alert-danger"/>
    </div>
        <div class="form-group">
            <label for="email">Email</label>
            <form:input path="email"  class="form-control" id="email" placeholder="Enter email"/>
            <form:errors path="email" cssClass="alert-danger"/>

        </div>

    <div class="form-group">
        <label for="password">Password</label>
        <form:password path="password"  class="form-control" id="password" placeholder="Enter password"/>
        <form:errors path="password" cssClass="alert-danger"/>

    </div>
        <div class="form-group">
            <label for="password">Confirm Password</label>
            <form:password path="confirmPassword"  class="form-control" id="confirmPassword" placeholder="Enter password"/>
            <form:errors path="confirmPassword" cssClass="alert-danger"/>

        </div>
        <c:if test="${not empty passwordError}">
        <p class="error">${passwordError}</p>
        </c:if>



     <div class="text-center">
        <input type="submit" value="Submit" class="btn btn-danger px-5"/>
     </div>
</form:form>
</body>
</html>

