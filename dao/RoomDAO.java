package com.dao;

import com.dbconnection.DBConnection;
import com.model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class RoomDAO {

    // ADD ROOM
    public void addRoom(Room r) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO rooms VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, r.getRoomNumber());
            ps.setString(2, r.getRoomType());
            ps.setDouble(3, r.getPrice());
            ps.setString(4, r.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Room Added Successfully");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // VIEW ROOMS
    public void viewRooms() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM rooms");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("room_number") + " " +
                        rs.getString("room_type") + " " +
                        rs.getDouble("price") + " " +
                        rs.getString("status")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}