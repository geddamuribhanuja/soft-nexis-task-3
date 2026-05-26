<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Add Contact</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h2>Add Contact</h2>

    <form action="${pageContext.request.contextPath}/contacts/add"
          method="post">

        <input type="text"
               name="name"
               placeholder="Enter Name">

        <div class="error">
            ${nameError}
        </div>

        <input type="text"
               name="email"
               placeholder="Enter Email">

        <div class="error">
            ${emailError}
        </div>

        <input type="text"
               name="phone"
               placeholder="Enter Phone">

        <div class="error">
            ${phoneError}
        </div>

        <button type="submit">
            Save Contact
        </button>

    </form>

</div>

</body>
</html>