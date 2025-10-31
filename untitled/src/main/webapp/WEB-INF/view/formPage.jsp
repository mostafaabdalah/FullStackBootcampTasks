<html>
<head>


    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/style.css"/>

</head>
<body>
<h1> Welcome to Calculator App</h1>
    <form action="${pageContext.request.contextPath}/processForm" method="get">
        <input type="text" placeholder="Year" name="year">
        <input type="text" placeholder="Month" name="month">
        <input type="text" placeholder="Day" name="day">

        <input type="submit" class="btn btn-danger">


    </form>
</body>
</html>

