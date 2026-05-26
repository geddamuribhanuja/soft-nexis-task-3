<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.contactmanager.model.Contact" %>

<html>
<head>
    <title>Contact List</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="container">

    <h2>Contact Manager</h2>

    <form action="${pageContext.request.contextPath}/contacts"
          method="get">

        <input type="text"
               name="keyword"
               placeholder="Search Contact">

        <button type="submit">
            Search
        </button>

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/contacts/add">
        Add Contact
    </a>

    <br><br>

    <table>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
        </tr>

        <%
            List<Contact> contacts =
                    (List<Contact>) request.getAttribute("contacts");

            if (contacts != null) {

                for (Contact c : contacts) {
        %>

        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getName() %></td>
            <td><%= c.getEmail() %></td>
            <td><%= c.getPhone() %></td>
        </tr>

        <%
                }
            }
        %>

    </table>

</div>

</body>
</html>