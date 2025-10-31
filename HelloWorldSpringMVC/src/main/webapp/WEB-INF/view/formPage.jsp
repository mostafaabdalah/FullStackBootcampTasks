<html>
<head>

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/style.css"/>
    <title>User Form </title>
</head>
<body>
<h1>Enter Your Details</h1>
  <%--  <form action="processForm" >
        <input type="text" placeholder="Day" name="day">
        <input type="text" placeholder="Month" name="month">
        <input type="text" placeholder="Year" name="year">

        <input type="submit" class="btn btn-danger">
   </form>--%>

<form action="processForm">
    <div class="form-group">
        <label for="firstname">FirstName</label>
        <input type="text" placeholder="FirstName" name="firstname"  id="firstname" class="form-control">
    </div>
    <div class="form-group">
        <label for="lastname">LastName</label>
        <input type="text" placeholder="LastName"  name = "lastname" id="lastname" class="form-control">
    </div>
    <div class="form-group">
        <label for="email">Email</label>
        <input type="text" placeholder="Email"  name = "email" id="email" class="form-control">
    </div>
    <div class="form-group">
        <label for="date">Date</label>
        <input type="date" placeholder="Date"  name = "dob" id="date" class="form-control">
    </div>
    <div class="form-group">
        <label for="city">City</label>
        <input type="text" placeholder="City"  name = "city" id="city" class="form-control">
    </div>
    <button type="submit" class="btn btn-primary">Submit</button>
</form>
</body>
</html>

