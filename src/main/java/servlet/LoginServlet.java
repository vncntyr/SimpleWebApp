/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.servlet.ServletContext;

import static model.Security.*;
/**
 *
 * @author Alfred Fernandez
 */
public class LoginServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        } catch(Exception e){
            e.printStackTrace(response.getWriter());
        }
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        ServletContext context = getServletContext();
        String port = context.getInitParameter("port");
        String dbName = context.getInitParameter("dbName");
        String dbUser = context.getInitParameter("dbUser");
        String dbPass = context.getInitParameter("dbPass");
        
        String loginUser = request.getParameter("username");
        String loginPassword = encrypt((String) request.getParameter("password"));
        
        String connStr = "jdbc:mysql://localhost:" + port + "/" + dbName + "?user=" + dbUser + "&password=" + dbPass + "&useSSL=false&allowPublicKeyRetrieval=true";
        try(Connection conn = DriverManager.getConnection(connStr)){
               out.println("Connected: "+loginUser);
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users WHERE user_name=? AND password=?");
            stmt.setString(1, loginUser);
            stmt.setString(2, loginPassword);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                String role = rs.getString("role");
                request.getSession().setAttribute("username", loginUser);
                request.getSession().setAttribute("role", role);
                if(role.equals("user")) response.sendRedirect("landing.jsp");
                if(role.equals("admin")) response.sendRedirect("admin.jsp");
// TODO: redirect instead to adminCaptcha 
            } else{
//                response.sendRedirect("error.jsp");
                  out.println(loginUser + "\n");
                  out.println(loginPassword);
            } 
        } catch (Exception e){
               e.printStackTrace(out);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
