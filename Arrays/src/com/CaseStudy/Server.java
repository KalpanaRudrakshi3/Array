//package com.CaseStudy;
//
//import java.io.*;
//import java.sql.*;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@WebServlet("/tasks")
//public class TaskServlet extends HttpServlet {
////
//    // Database details
//    private static final String URL =
//        "jdbc:mysql://localhost:3306/task_management";
//
//    private static final String USER = "root";
//
//    private static final String PASSWORD = "your_password";
//
//    // Database connection method
//    private Connection getConnection() throws SQLException {
//
//        return DriverManager.getConnection(
//            URL, USER, PASSWORD
//        );
//    }
//
//    // doGet() - Retrieve all tasks
//    @Override
//    protected void doGet(
//        HttpServletRequest request,
//        HttpServletResponse response
//    ) throws ServletException, IOException {
//
//        response.setContentType("text/html;charset=UTF-8");
//
//        PrintWriter out = response.getWriter();
//
//        String userIdText = request.getParameter("userId");
//
//        if (userIdText == null || userIdText.trim().isEmpty()) {
//
//            out.println("<h2>Enter User ID</h2>");
//            out.println("<form method='get' action='tasks'>");
//            out.println("<input type='number' name='userId' required>");
//            out.println("<button type='submit'>View Tasks</button>");
//            out.println("</form>");
//
//            return;
//        }
//
//        try {
//
//            int userId = Integer.parseInt(userIdText);
//
//            Connection con = getConnection();
//
//            String sql =
//                "SELECT * FROM tasks WHERE user_id = ?";
//
//            PreparedStatement ps =
//                con.prepareStatement(sql);
//
//            ps.setInt(1, userId);
//
//            ResultSet rs = ps.executeQuery();
//
//            out.println("<html><body>");
//
//            out.println("<h2>Task Management System</h2>");
//
//            out.println("<h3>Tasks of User: " + userId + "</h3>");
//
//            while (rs.next()) {
//
//                int taskId = rs.getInt("task_id");
//
//                String description =
//                    rs.getString("task_description");
//
//                String priority =
//                    rs.getString("priority");
//
//                String status =
//                    rs.getString("status");
//
//                out.println("<hr>");
//
//                out.println("<h3>Task ID: " + taskId + "</h3>");
//
//                out.println("<p>Description: " +
//                    escapeHtml(description) + "</p>");
//
//                out.println("<p>Priority: " +
//                    escapeHtml(priority) + "</p>");
//
//                out.println("<p>Status: " +
//                    escapeHtml(status) + "</p>");
//
//                // Update form
//                out.println("<form method='post' action='tasks'>");
//
//                out.println("<input type='hidden' name='userId' value='"
//                    + userId + "'>");
//
//                out.println("<input type='hidden' name='taskId' value='"
//                    + taskId + "'>");
//
//                out.println("Description:");
//
//                out.println("<input type='text' name='description' value='"
//                    + escapeHtml(description) + "' required>");
//
//                out.println("<br><br>");
//
//                out.println("Priority:");
//
//                out.println("<select name='priority'>");
//
//                out.println("<option " +
//                    selected(priority, "Low") + ">Low</option>");
//
//                out.println("<option " +
//                    selected(priority, "Medium") + ">Medium</option>");
//
//                out.println("<option " +
//                    selected(priority, "High") + ">High</option>");
//
//                out.println("</select>");
//
//                out.println("<br><br>");
//
//                out.println("Status:");
//
//                out.println("<select name='status'>");
//
//                out.println("<option " +
//                    selected(status, "Pending") + ">Pending</option>");
//
//                out.println("<option " +
//                    selected(status, "In Progress") + ">In Progress</option>");
//
//                out.println("<option " +
//                    selected(status, "Completed") + ">Completed</option>");
//
//                out.println("</select>");
//
//                out.println("<br><br>");
//
//                out.println("<button type='submit'>Update Task</button>");
//
//                out.println("</form>");
//            }
//
//            out.println("</body></html>");
//
//            rs.close();
//            ps.close();
//            con.close();
//
//        } catch (Exception e) {
//
//            out.println("Error: " + escapeHtml(e.getMessage()));
//        }
//    }
//
//    // doPost() - Update task details
//    @Override
//    protected void doPost(
//        HttpServletRequest request,
//        HttpServletResponse response
//    ) throws ServletException, IOException {
//
//        request.setCharacterEncoding("UTF-8");
//
//        response.setContentType("text/html;charset=UTF-8");
//
//        PrintWriter out = response.getWriter();
//
//        try {
//
//            int userId = Integer.parseInt(
//                request.getParameter("userId")
//            );
//
//            int taskId = Integer.parseInt(
//                request.getParameter("taskId")
//            );
//
//            String description =
//                request.getParameter("description");
//
//            String priority =
//                request.getParameter("priority");
//
//            String status =
//                request.getParameter("status");
//
//            if (description == null || description.trim().isEmpty()
//                || priority == null || status == null) {
//
//                out.println("Please enter all task details.");
//                return;
//            }
//
//            if (!status.equals("Pending")
//                && !status.equals("In Progress")
//                && !status.equals("Completed")) {
//
//                out.println("Invalid task status.");
//                return;
//            }
//
//            if (!priority.equals("Low")
//                && !priority.equals("Medium")
//                && !priority.equals("High")) {
//
//                out.println("Invalid priority.");
//                return;
//            }
//
//            Connection con = getConnection();
//
//            String sql =
//                "UPDATE tasks SET task_description = ?, " +
//                "priority = ?, status = ? " +
//                "WHERE task_id = ? AND user_id = ?";
//
//            PreparedStatement ps =
//                con.prepareStatement(sql);
//
//            ps.setString(1, description);
//            ps.setString(2, priority);
//            ps.setString(3, status);
//            ps.setInt(4, taskId);
//            ps.setInt(5, userId);
//
//            int rows = ps.executeUpdate();
//
//            out.println("<html><body>");
//
//            if (rows > 0) {
//
//                out.println("<h2>Task Updated Successfully!</h2>");
//
//                // Retrieve updated details
//                String selectSql =
//                    "SELECT * FROM tasks " +
//                    "WHERE task_id = ? AND user_id = ?";
//
//                PreparedStatement ps2 =
//                    con.prepareStatement(selectSql);
//
//                ps2.setInt(1, taskId);
//                ps2.setInt(2, userId);
//
//                ResultSet rs = ps2.executeQuery();
//
//                if (rs.next()) {
//
//                    out.println("<h3>Updated Task Details</h3>");
//
//                    out.println("<p>Task ID: " +
//                        rs.getInt("task_id") + "</p>");
//
//                    out.println("<p>Description: " +
//                        escapeHtml(rs.getString("task_description"))
//                        + "</p>");
//
//                    out.println("<p>Priority: " +
//                        escapeHtml(rs.getString("priority")) + "</p>");
//
//                    out.println("<p>Status: " +
//                        escapeHtml(rs.getString("status")) + "</p>");
//                }
//
//                rs.close();
//                ps2.close();
//
//            } else {
//
//                out.println("<h2>Task Not Found!</h2>");
//            }
//
//            out.println("<br><a href='tasks?userId=" +
//                userId + "'>View All Tasks</a>");
//
//            out.println("</body></html>");
//
//            ps.close();
//            con.close();
//
//        } catch (Exception e) {
//
//            out.println("Error: " + escapeHtml(e.getMessage()));
//        }
//    }
//
//    // HTML safety helper
//    private String escapeHtml(String value) {
//
//        if (value == null) {
//            return "";
//        }
//
//        return value.replace("&", "&amp;")
//                    .replace("<", "&lt;")
//                    .replace(">", "&gt;")
//                    .replace("\"", "&quot;")
//                    .replace("'", "&#39;");
//    }
//
//    // Select correct dropdown option
//    private String selected(String actual, String option) {
//
//        if (actual != null && actual.equals(option)) {
//            return "selected";
//        }
//
//        return "";
//    }
//}
