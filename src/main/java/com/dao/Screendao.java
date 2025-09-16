package com.dao;

import com.util.Dbutil;
import com.model.Screen;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.dao.Theaterdao;
import com.model.Theater;

public class Screendao {

    public List<Screen> getScreensByTheater(int theaterId) {
        List<Screen> screens = new ArrayList<>();
        Connection con = null;
        PreparedStatement smt = null;
        ResultSet rs = null;
        Theater theater =null;
        try {
        	Theaterdao dao = new Theaterdao();
        	theater = dao.getTheaterById(theaterId);
            con = Dbutil.getConnection();
            String query = "SELECT screen_id, name, total_seats FROM screens WHERE theater_id = ?";
            smt = con.prepareStatement(query);
            smt.setInt(1, theaterId);
            rs = smt.executeQuery();
            
            while (rs.next()) {
                Screen screen = new Screen();
                screen.setScreenId(rs.getInt("screen_id"));
                screen.setName(rs.getString("name"));
                screen.setTotalSeats(rs.getInt("total_seats"));
                screen.setTheater(theater);
                screens.add(screen);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        	try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            Dbutil.close(smt, con);
        }
        return screens;
    };
    
    public Screen getScreensById(int theaterId , int screenId) {
    	Screen screen = new Screen();
        Connection con = null;
        PreparedStatement smt = null;
        ResultSet rs = null;
        Theater theater =null;
        try {
        	Theaterdao dao = new Theaterdao();
        	theater = dao.getTheaterById(theaterId);
            con = Dbutil.getConnection();
            String query = "SELECT * FROM screens WHERE theater_id = ? and screen_id=?";
            smt = con.prepareStatement(query);
            smt.setInt(1, theaterId);
            smt.setInt(2, screenId);
            rs = smt.executeQuery();
            
            if (rs.next()) {
               
                screen.setScreenId(rs.getInt("screen_id"));
                screen.setName(rs.getString("name"));
                screen.setTotalSeats(rs.getInt("total_seats"));
                screen.setTheater(theater);
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        	try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            Dbutil.close(smt, con);
        }
        return screen;
    };
    
    public boolean addScreen(Screen screen , int theaterId) {
    	Connection con =null;
    	PreparedStatement smt = null;
    	boolean created = false;
    	try {
    		con = Dbutil.getConnection();
    		String query = "insert into screens (theater_id , name, total_seats) values(?,?,?)";
    		smt = con.prepareStatement(query);
    		smt.setInt(1, theaterId);
            smt.setString(2, screen.getName());
            smt.setInt(3, screen.getTotalSeats());
            int res = smt.executeUpdate();
            if(res>0) {
            	created=true;
            }
    	}catch(Exception e) {
			e.printStackTrace();
		}finally {
			Dbutil.close(smt, con);
		}
		return created;
    };
    
    public Screen getScreenByOnlyId(int id) {
    	Screen screen = new Screen();
        Connection con = null;
        PreparedStatement smt = null;
        ResultSet rs = null;
        Theater theater = null;       
        Theaterdao theaterdao = new Theaterdao();
        try {
            con = Dbutil.getConnection();
            String query = "SELECT * FROM screens WHERE screen_id=?";
            smt = con.prepareStatement(query);
            smt.setInt(1, id);
            rs = smt.executeQuery();
            
            if (rs.next()) {
               
                screen.setScreenId(rs.getInt("screen_id"));
                screen.setName(rs.getString("name"));
                screen.setTotalSeats(rs.getInt("total_seats"));
                screen.setTheater(theaterdao.getTheaterById(rs.getInt("theater_id")));
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        	try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            Dbutil.close(smt, con);
        }
        return screen;
    }
}