package com.main;

import com.dao.BookingDAO;
import com.dao.CustomerDAO;
import com.dao.LoginDAO;
import com.dao.RoomDAO;

import com.model.Customer;
import com.model.Room;

import java.util.Scanner;

public class HotelManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LoginDAO login = new LoginDAO();

        System.out.println("===== HOTEL MANAGEMENT SYSTEM =====");

        System.out.print("Enter Username : ");
        String username = sc.next();

        System.out.print("Enter Password : ");
        String password = sc.next();

        boolean status = login.login(username, password);

        if (status) {

            System.out.println("Login Successful");

            CustomerDAO cd = new CustomerDAO();
            RoomDAO rd = new RoomDAO();
            BookingDAO bd = new BookingDAO();

            while (true) {

                System.out.println("\n===== MENU =====");

                System.out.println("1. Add Customer");
                System.out.println("2. View Customers");
                System.out.println("3. Delete Customer");

                System.out.println("4. Add Room");
                System.out.println("5. View Rooms");

                System.out.println("6. Check-In Customer");
                System.out.println("7. Check-Out Customer");

                System.out.println("8. Exit");

                System.out.print("Enter Choice : ");

                int ch = sc.nextInt();

                switch (ch) {

                    // ADD CUSTOMER
                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter Contact : ");
                        String contact = sc.nextLine();

                        System.out.print("Enter Address : ");
                        String address = sc.nextLine();

                        System.out.print("Enter ID Proof : ");
                        String proof = sc.nextLine();

                        Customer c =
                                new Customer(name, contact, address, proof);

                        cd.addCustomer(c);

                        break;

                    // VIEW CUSTOMERS
                    case 2:

                        cd.viewCustomers();

                        break;

                    // DELETE CUSTOMER
                    case 3:

                        System.out.print("Enter Customer ID : ");
                        int customerId = sc.nextInt();

                        cd.deleteCustomer(customerId);

                        break;

                    // ADD ROOM
                    case 4:

                        System.out.print("Enter Room Number : ");
                        int roomNo = sc.nextInt();

                        System.out.print("Enter Room Type : ");
                        String type = sc.next();

                        System.out.print("Enter Price : ");
                        double price = sc.nextDouble();

                        Room r =
                                new Room(roomNo, type, price, "Available");

                        rd.addRoom(r);

                        break;

                    // VIEW ROOMS
                    case 5:

                        rd.viewRooms();

                        break;

                    // CHECK-IN
                    case 6:

                        System.out.print("Enter Customer ID : ");
                        int cid = sc.nextInt();

                        System.out.print("Enter Room Number : ");
                        int rno = sc.nextInt();

                        bd.checkIn(cid, rno);

                        break;

                    // CHECK-OUT
                    case 7:

                        System.out.print("Enter Booking ID : ");
                        int bid = sc.nextInt();

                        System.out.print("Enter Total Bill : ");
                        double bill = sc.nextDouble();

                        bd.checkOut(bid, bill);

                        break;

                    // EXIT
                    case 8:

                        System.out.println("Thank You...");
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }

        } else {

            System.out.println("Invalid Username or Password");
        }
    }
}