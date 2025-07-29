<%-- 
    Document   : user
    Created on : 07 29, 25, 7:26:02 PM
    Author     : WINDOWS 11
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%  String username="";
    try{
        username = (String) request.getSession().getAttribute("username");
    } catch(NullPointerException e) {
        response.sendRedirect("index.jsp");
    }
    if(username == null || username.isEmpty()) response.sendRedirect("error.jsp");
//    if(role.isEmpty() || !role.equals("user")){
//        response.sendRedirect("error.jsp");
//    }
   
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>SWA | User Page</title>
    </head>
    <body>
        <h1>User Logged in: <%=username%></h1>
    </body>
</html>
