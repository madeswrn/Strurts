package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Ticket;
import com.util.Dbutil;


public class Ticketsdao {
	public List<Ticket> ticketsBooked(int showId){
		List<Ticket> tickets = new ArrayList<>();
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs =null;
		try {
			con = Dbutil.getConnection();
			String querry = "SELECT T.*\n"
					+ "FROM tickets AS T\n"
					+ "JOIN bookings AS B\n"
					+ "ON T.booking_id = B.booking_id\n"
					+ "WHERE B.show_id = ?;";
			smt = con.prepareStatement(querry);
			rs = smt.executeQuery();
			Bookingsdao bookingsdao = new Bookingsdao();
			Seatdao seatsdao = new Seatdao();
			while(rs.next()) {
				Ticket ticket = new Ticket();
				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setBooking(bookingsdao.getBookingById(rs.getInt("booking_time")));
				ticket.setSeat(seatsdao.getSeatById(rs.getInt("seat_id")));
				ticket.setPrice(rs.getDouble("price"));
				ticket.setStatus(rs.getString("status"));
				tickets.add(ticket);
			}
		}catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		return tickets;
	};
	
	public List<Ticket> getTicketsByBookingId(int bookingId){
		List<Ticket> tickets=new ArrayList<>();
		Connection con =null;
		PreparedStatement smt =null;
		ResultSet rs =null;
		try {
			con=Dbutil.getConnection();
			String querry = "select * from tickets where booking_id=?";
			smt = con.prepareStatement(querry);
			rs = smt.executeQuery();
			Bookingsdao bookingsdao = new Bookingsdao();
			Seatdao seatsdao = new Seatdao();
			while(rs.next()) {
				Ticket ticket = new Ticket();
				ticket.setTicketId(rs.getInt("ticket_id"));
				ticket.setBooking(bookingsdao.getBookingById(rs.getInt("booking_time")));
				ticket.setSeat(seatsdao.getSeatById(rs.getInt("seat_id")));
				ticket.setPrice(rs.getDouble("price"));
				ticket.setStatus(rs.getString("status"));
				tickets.add(ticket);
			}
		}catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		return tickets;
	}
}
