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
    </div>

    <div class="form-group">
        <label for="password">Password</label>
    <form:password path="password"  class="form-control" id="password" placeholder="Enter password"/>
   </div>
    <div class="form-group">
        <label for="country">Country</label>
        <form:select path="country" id="country" class="form-control">
            <form:option value="Egypt" label="EGY"/>
            <form:option value="Brazil" label="BRA"/>
            <form:option value="United Kingdom" label="UK"/>
        </form:select>
    </div>

    <div class="form-group">
        <label>Programming Language</label><br>
        <div class="form-check">
            <form:radiobutton path="programmingLanguage" value="Java" class="form-check-input" id="java"/>
            <label class="form-check-label" for="java">Java</label>
        </div>
        <div class="form-check">
            <form:radiobutton path="programmingLanguage" value="C#" class="form-check-input" id="csharp"/>
            <label class="form-check-label" for="csharp">C#</label>
        </div>
        <div class="form-check">
            <form:radiobutton path="programmingLanguage" value="Python" class="form-check-input" id="python"/>
            <label class="form-check-label" for="python">Python</label>
        </div>
    </div>

    <div class="form-group">
        <label>Operating Systems</label><br>
        <div class="form-check">
            <form:checkbox path="operatingSystems" value="Windows" class="form-check-input" id="windows"/>
            <label class="form-check-label" for="windows">Windows</label>
        </div>
        <div class="form-check">
            <form:checkbox path="operatingSystems" value="Linux" class="form-check-input" id="linux"/>
            <label class="form-check-label" for="linux">Linux</label>
        </div>
        <div class="form-check">
            <form:checkbox path="operatingSystems" value="Mac" class="form-check-input" id="mac"/>
            <label class="form-check-label" for="mac">Mac</label>
        </div>
    </div>

     <div class="text-center">
        <input type="submit" value="Submit" class="btn btn-danger px-5"/>
     </div>
</form:form>
</body>
</html>

