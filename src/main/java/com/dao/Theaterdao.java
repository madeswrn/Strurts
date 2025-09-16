package com.dao;
import com.util.Dbutil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Theater;

public class Theaterdao {
	 public List<Theater> getAllTheaters(){
		 List<Theater> listOfTheater = new ArrayList<>();
		 Connection con =null;
		 PreparedStatement smt=null;
		 ResultSet rs =null;
		 try {
			 con = Dbutil.getConnection();
			 String query = "select * from theaters";
			 smt = con.prepareStatement(query);
			 rs = smt.executeQuery();
			 while(rs.next()) {
				 Theater obj =new Theater();
				 obj.setName(rs.getNString("name"));
				 obj.setArea(rs.getString("area"));
				 obj.setTheater_id(rs.getInt("theater_id"));
				 listOfTheater.add(obj);
			 }
			 
		 }catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		 
		 return listOfTheater;
	 };
	 
	 public List<Theater> getAllheatersByMovieId(int id){
		 List<Theater> listOfTheater = new ArrayList<>();
		 Connection con =null;
		 PreparedStatement smt=null;
		 ResultSet rs =null;
		 try {
			 con = Dbutil.getConnection();
			 String query = "SELECT *\n"
			 		+ "FROM theaters\n"
			 		+ "WHERE theater_id IN (\n"
			 		+ "  SELECT screens.theater_id\n"
			 		+ "  FROM shows\n"
			 		+ "  JOIN screens ON shows.screen_id = screens.screen_id\n"
			 		+ "  WHERE shows.movie_id = ?\n"
			 		+ ");";
			 smt = con.prepareStatement(query);
			 smt.setInt(1, id);
			 rs = smt.executeQuery();
			 while(rs.next()) {
				 Theater obj =new Theater();
				 obj.setName(rs.getNString("name"));
				 obj.setArea(rs.getString("area"));
				 obj.setTheater_id(rs.getInt("theater_id"));
				 listOfTheater.add(obj);
			 }
			 
		 }catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		 
		 return listOfTheater;
	 };
	 
	 public boolean addTheater(String name , String area) {
		 Connection con = null;
		 PreparedStatement smt =null;
		 boolean created = false;
		 try {
			 con = Dbutil.getConnection();
			 String query="insert into theaters (name ,area) values(?,?)";
			 smt =con.prepareStatement(query);
			 smt.setString(1, name);
			 smt.setString(2, area);
			 int rs = smt.executeUpdate();
				if(rs>0) created=true;
			}catch(Exception e) {
				e.printStackTrace();
			}finally {
				Dbutil.close(smt, con);
			}
			return created;
		 };
		 
	public Theater getTheaterById(int id) {
		Theater theater  = new Theater();
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs =null;
		try {
			con = Dbutil.getConnection();
			String query = "select * from theaters where theater_id =?";
			smt = con.prepareStatement(query);
			smt.setInt(1, id);
			rs = smt.executeQuery();
			if(rs.next()) {
				theater.setName(rs.getString("name"));
				theater.setArea(rs.getString("area"));
				theater.setTheater_id(id);
			 };
		
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return theater;
	};
	
	public boolean updateTheater(Theater theater) {
	    Connection con = null;
	    PreparedStatement smt = null;
	    boolean updated = false;
	    try {
	        con = Dbutil.getConnection();
	        String query = "UPDATE theaters SET name = ?, area = ? WHERE theater_id = ?";
	        smt = con.prepareStatement(query);
	        smt.setString(1, theater.getName());
	        smt.setString(2, theater.getArea());
	        smt.setInt(3, theater.getTheater_id());

	        int rowsAffected = smt.executeUpdate();
	        if (rowsAffected > 0) {
	            updated = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        Dbutil.close(smt, con);
	    }
	    return updated;
	}
	
	public boolean deleteTheater(int theaterId) {
	    Connection con = null;
	    PreparedStatement smt = null;
	    boolean deleted = false;
	    try {
	        con = Dbutil.getConnection();
	        String query = "DELETE FROM theaters WHERE theater_id = ?";
	        smt = con.prepareStatement(query);
	        smt.setInt(1, theaterId);

	        int rowsAffected = smt.executeUpdate();
	        if (rowsAffected > 0) {
	            deleted = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        Dbutil.close(smt, con);
	    }
	    return deleted;
	}
}
