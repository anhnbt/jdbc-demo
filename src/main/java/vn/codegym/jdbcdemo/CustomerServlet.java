package vn.codegym.jdbcdemo;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "customerServlet", value = "/customers")
public class CustomerServlet extends HttpServlet {

    public static final String SELECT_ALL_CUSTOMER = "select * from customers";
    public static final String INSERT_CUSTOMERS_SQL = "insert into customers (customerNumber, customerName, contactLastName, contactFirstName, phone, addressLine1, city, country) values (?, ?, ?, ?, ?, ?, ?, ?);";

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "create":
                RequestDispatcher dispatcher = request.getRequestDispatcher("customer-create.jsp");
                dispatcher.forward(request, response);
                break;
            // update render form
            // delete render confirm
            // search
            default:
                listCustomers(request, response);
        }
        
    }

    private static void listCustomers(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Customer> customers = new ArrayList<>();
        // try-with-resources: tự động đóng kết nối sau khi sử dụng xong
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Connection: " + conn);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(SELECT_ALL_CUSTOMER);
            while (rs.next()) {
                int customerId = rs.getInt("customerNumber");
                String customerName = rs.getString("customerName");
                String phone = rs.getString("phone");
                String city = rs.getString("city");
                String country = rs.getString("country");
                customers.add(new Customer(customerId, customerName, phone, city, country));
//                System.out.println(customerName + " - " + phone + " - " + city + " - " + country);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("customer-list.jsp");
        request.setAttribute("customers", customers);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // tach create/update
        String customerNumber = req.getParameter("customerNumber");
        String customerName = req.getParameter("customerName");
        String contactLastName = req.getParameter("contactLastName");
        String contactFirstName = req.getParameter("contactFirstName");
        String phone = req.getParameter("phone");
        String addressLine1 = req.getParameter("addressLine1");
        String city = req.getParameter("city");
        String country = req.getParameter("country");

        Connection conn = DBConnection.getConnection();
        // try-catch-finally
        try {
            PreparedStatement pStmt = conn.prepareStatement(INSERT_CUSTOMERS_SQL);
            pStmt.setInt(1, Integer.parseInt(customerNumber));
            pStmt.setString(2, customerName);
            pStmt.setString(3, contactLastName);
            pStmt.setString(4, contactFirstName);
            pStmt.setString(5, phone);
            pStmt.setString(6, addressLine1);
            pStmt.setString(7, city);
            pStmt.setString(8, country);
            if (pStmt.executeUpdate() > 0) {
                System.out.println("Customer inserted successfully");
            } else {
                System.out.println("Customer insertion failed");
            }
            resp.sendRedirect("customers");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                conn.close();
            } catch (SQLException e) {}
        }

    }

    public void destroy() {
    }
}