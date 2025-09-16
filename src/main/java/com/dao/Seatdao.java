package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Seat;

import com.util.Dbutil;

public class Seatdao {
	 
	public Seat getSeatById(int id) {
		Seat seat  = new Seat();
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs =null;
		try {
			con = Dbutil.getConnection();
			String query = "select * from seats where seat_id =?";
			smt = con.prepareStatement(query);
			smt.setInt(1, id);
			rs = smt.executeQuery();
			Screendao screendao  = new Screendao();
			if(rs.next()) {
				seat.setSeatId(rs.getInt("seat_id"));
				seat.setScreen(screendao.getScreenByOnlyId(rs.getInt("screen_id")));
				seat.setSeatNumber(rs.getInt("seat_number"));
				seat.setSeatType(rs.getString("seat_type"));
			 };
		
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return seat;
	};
	
	public List<Integer> getAllBookedSeatsByShowId(int showId){
		List<Integer> bookedSeats = new ArrayList<>();
		Connection con =null;
		PreparedStatement smt = null;
		ResultSet rs = null;
		try {
			con =Dbutil.getConnection();
			String query ="SELECT T.seat_id\n"
					+ "FROM tickets AS T\n"
					+ "JOIN bookings AS B\n"
					+ "ON T.booking_id = B.booking_id\n"
					+ "WHERE B.show_id = ?;";
			smt= con.prepareStatement(query);
			smt.setInt(1, showId);
			rs = smt.executeQuery();
			while(rs.next()) {
				bookedSeats.add(rs.getInt("seat_id"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return bookedSeats;
	}
	
	public List<Seat> getAllSeatsByScreenId(int screenId){
		List<Seat> seats = new ArrayList<>();
		Connection con =null;
		PreparedStatement smt = null;
		ResultSet rs = null;
		try {
			con =Dbutil.getConnection();
			String query ="select * from seats where screen_id=?";
			smt= con.prepareStatement(query);
			smt.setInt(1, screenId);
			rs = smt.executeQuery();
			Screendao screendao = new Screendao();
			while(rs.next()) {
				Seat seat = new Seat();
				seat.setSeatId(rs.getInt("seat_id"));
				seat.setScreen(screendao.getScreenByOnlyId(rs.getInt("screen_id")));
				seat.setSeatNumber(rs.getInt("seat_number"));
				seat.setSeatType(rs.getString("seat_type"));
				seats.add(seat);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return seats;
	}
	
	public boolean createTickets(Connection con ,int BookingId , List<Integer> seats , double price, String status) {
		PreparedStatement smt = null;
		int[] res;
		boolean rs =false;
		try {
			con=Dbutil.getConnection();
			String query ="insert into tickets(booking_id,seat_id,price,status) values(?,?,?,?);";
			smt = con.prepareStatement(query);
			for(int seatId : seats) {
				smt.setInt(1, BookingId);
				smt.setInt(2, seatId);
				smt.setDouble(3, price);
				smt.setString(4, status);
				smt.addBatch();
			}
		  res =smt.executeBatch();
		  if(res.length>0) rs =true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rs;
	}
	
}
