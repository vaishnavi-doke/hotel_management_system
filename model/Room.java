package com.model;


	public class Room {

	    private int roomNumber;
	    private String roomType;
	    private double price;
	    private String status;

	    public Room(int roomNumber, String roomType,
	                double price, String status) {

	        this.roomNumber = roomNumber;
	        this.roomType = roomType;
	        this.price = price;
	        this.status = status;
	    }

	    public int getRoomNumber() {
	        return roomNumber;
	    }

	    public String getRoomType() {
	        return roomType;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public String getStatus() {
	        return status;
	    }
	}


