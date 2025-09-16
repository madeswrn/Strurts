package com.dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

import com.model.Booking;
import com.model.Show;
import com.model.User;
import com.util.Dbutil;



public class Bookingsdao {
	
	public Booking getBookingById(int id) {
		Booking booking  = new Booking();
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs =null;
		try {
			con = Dbutil.getConnection();
			String query = "select * from bookings where booking_id =?";
			smt = con.prepareStatement(query);
			smt.setInt(1, id);
			rs = smt.executeQuery();
			Userdao userdao = new Userdao();
			Showsdao showdao = new Showsdao();
			Ticketsdao ticketdao = new Ticketsdao();
			if(rs.next()) {
				booking.setBookingId(rs.getInt("booking_id"));
				booking.setUser(userdao.getUserById(rs.getInt("user_id")));
				booking.setShow(showdao.getShowById(rs.getInt("show_id")));
				booking.setBookingTime(rs.getTime("booking_time"));
				booking.setStatus(rs.getString("status"));
				booking.setTickets(ticketdao.getTicketsByBookingId(rs.getInt("booking_id")));
			 };
		
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return booking;
	}
	
	public int createBooking(Connection con  , int userId  , int showId , Timestamp bookingTime ,String status ) {
	        PreparedStatement smt = null;
	        ResultSet rs = null;
	        int bookingId = -1;
	        
	        try {
	            con = Dbutil.getConnection();
	            String query = "insert into bookings(user_id, show_id, booking_time, status) values(?, ?, ?, ?);";
	            smt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
	            smt.setInt(1, userId);
	            smt.setInt(2, showId);
	            smt.setTimestamp(3, bookingTime); 
	            smt.setString(4, status);
	            
	            int affectedRows = smt.executeUpdate();
	            
	            if (affectedRows > 0) {
	                rs = smt.getGeneratedKeys();
	                if (rs.next()) {
	                    bookingId = rs.getInt(1); 
	                }
	            }
	        } catch(Exception e) {
	            //e.printStackTrace();
	        	return -1;
	        }
	      
	        return bookingId;
	};
	
	public int getBookingIdByUserIdShowId(int userId , int showId) {
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs = null;
		int bookingId= -1;
		try {
			con = Dbutil.getConnection();
			String query = "select booking_id from bookings where user_id =? and show_id =? ;";
			smt = con.prepareStatement(query);
			smt.setInt(1, userId);
			smt.setInt(2, showId);
			rs = smt.executeQuery();
			if(rs.next()) {
				bookingId = rs.getInt("booking_id");
			}
			 
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return bookingId;
	}
	
	// Inside your Bookingsdao.java
	public int processBookingTransaction(int userId, int showId, List<Integer> selectedSeatIds) {
	    Connection con = null;
	    int bookingId = -1;
	    try {
	        con = Dbutil.getConnection();
	        con.setAutoCommit(false);

	        SeatStateDao seatStateDao = new SeatStateDao();

	        // Phase 1: Check and lock seats, then change state to 'pending'
	        boolean seatsAvailable = seatStateDao.checkAndLockSeats(con, showId, selectedSeatIds);
	        if (!seatsAvailable) {
	            con.rollback();
	            return -1;
	        }
	        
	        System.out.println("----------------------------------------------");
            System.out.println("Seats are now in 'pending' state. You can manually check the database now.");
            System.out.println("The process will continue after a 30-second delay.");
            System.out.println("----------------------------------------------");
            
            // --- SIMULATED DELAY FOR MANUAL CHECKING ---
            // This loop allows you to check the database manually during a 30-second delay.
            // After the loop, the transaction will continue and commit or rollback.
            for (int i = 20; i > 0; i--) {
                System.out.print(i + "...");
                Thread.sleep(1000); // 1-second delay
            }
            System.out.println("\nResuming transaction...");
            
	        // Phase 2: Create a booking and tickets
	        Timestamp bookingTime = new Timestamp(System.currentTimeMillis());
	        bookingId = createBooking(con, userId, showId, bookingTime, "Confirmed");
	        
	        if (bookingId > 0) {
	            Seatdao seatdao = new Seatdao();
	            boolean ticketsCreated = seatdao.createTickets(con, bookingId, selectedSeatIds, 220.00, "Paid");

	            if (ticketsCreated) {
	                // Phase 3: Update state to 'booked' and commit
	                seatStateDao.updateSeatState(con, showId, selectedSeatIds, "booked");
	                con.commit();
	            } else {
	                con.rollback();
	                bookingId = -1;
	            }
	        } else {
	            con.rollback();
	            bookingId = -1;
	        }

	    } catch (Exception e) {
	        try { if (con != null) con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
	        e.printStackTrace();
	        bookingId = -1;
	    } finally {
	        try {
	            if (con != null) {
	                con.setAutoCommit(true);
	                con.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return bookingId;
	}

}
