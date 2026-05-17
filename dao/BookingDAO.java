package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.dbconnection.DBConnection;

public class BookingDAO {

    // CHECK-IN CUSTOMER
    public void checkIn(int customerId, int roomNumber) {

        try {

            Connection con = DBConnection.getConnection();

            // Check room availability
            String checkRoom =
                    "SELECT status FROM rooms WHERE room_number=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkRoom);

            checkPs.setInt(1, roomNumber);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                String status = rs.getString("status");

                if (status.equalsIgnoreCase("Occupied")) {

                    System.out.println("Room Already Occupied");
                    return;
                }
            }

            // Insert booking
            String bookingSql =
                    "INSERT INTO bookings(customer_id,room_number) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(bookingSql);

            ps.setInt(1, customerId);
            ps.setInt(2, roomNumber);

            ps.executeUpdate();

            // Update room status
            String updateRoom =
                    "UPDATE rooms SET status='Occupied' WHERE room_number=?";

            PreparedStatement ps2 =
                    con.prepareStatement(updateRoom);

            ps2.setInt(1, roomNumber);

            ps2.executeUpdate();

            System.out.println("Customer Checked-In Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CHECK-OUT CUSTOMER
    public void checkOut(int bookingId, double totalBill) {

        try {

            Connection con = DBConnection.getConnection();

            // Get room number from booking
            String getRoom =
                    "SELECT room_number FROM bookings WHERE booking_id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(getRoom);

            ps1.setInt(1, bookingId);

            ResultSet rs = ps1.executeQuery();

            int roomNumber = 0;

            if (rs.next()) {

                roomNumber = rs.getInt("room_number");
            }

            // Update booking table
            String sql =
                    "UPDATE bookings SET check_out=NOW(), total_bill=?, booking_status='Completed' WHERE booking_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setDouble(1, totalBill);
            ps.setInt(2, bookingId);

            int rows = ps.executeUpdate();

            // Update room status
            String updateRoom =
                    "UPDATE rooms SET status='Available' WHERE room_number=?";

            PreparedStatement ps2 =
                    con.prepareStatement(updateRoom);

            ps2.setInt(1, roomNumber);

            ps2.executeUpdate();

            if (rows > 0) {

                System.out.println("Check-Out Successful");
                System.out.println("Total Bill = " + totalBill);

            } else {

                System.out.println("Invalid Booking ID");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}