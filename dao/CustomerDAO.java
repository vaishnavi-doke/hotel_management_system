package com.dao;

import com.dbconnection.DBConnection;
import com.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CustomerDAO {

    // ADD CUSTOMER
    public void addCustomer(Customer c) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO customers(name,contact,address,id_proof) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getContact());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getIdProof());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Customer Added Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // VIEW CUSTOMERS
    public void viewCustomers() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM customers");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("customer_id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("contact") + " " +
                        rs.getString("address") + " " +
                        rs.getString("id_proof")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // DELETE CUSTOMER
    public void deleteCustomer(int customerId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "DELETE FROM customers WHERE customer_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Customer Deleted Successfully");

            } else {

                System.out.println("Customer ID Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}