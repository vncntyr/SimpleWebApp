<%-- 
    Document   : admin
    Created on : 07 29, 25, 7:27:51 PM
    Author     : WINDOWS 11
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="model.Users"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%  String username="";
    String role="";
    try{
        username = (String) request.getSession().getAttribute("username");
        role = (String) request.getSession().getAttribute("role");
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
        <title>SWA | Admin</title>
    </head>
    <body>
        <h1>User Logged in: <%=username%></h1>
<!-- TODO: change into divs -->
        <table>
            <tr>
                <th>user_name</th>
                <th>role</th>
            </tr>
                <!-- User List with Checkboxes -->
                <% ArrayList<String[]> arrList = Users.getUsers(role);
                   for(int i=0; i<arrList.size();i++){
                   String[] cur = arrList.get(i);%>
                    <tr class="user-list-item">
                        <td><%= cur[0]%></td>
                        <td><%= cur[1]%></td>
                    </tr>
                <%
                    }%>
        </table>
    </body>
</html>
