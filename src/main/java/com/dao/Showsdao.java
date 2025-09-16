package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Show;
import com.model.Theater;
import com.util.Dbutil;


public class Showsdao {
	
	public List<Show> getShowsByMovIdAndTheaterId(int movId , int theaterId) {
		List<Show> shows = new ArrayList<>();
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs=  null;
		
		try {
			con = Dbutil.getConnection();
			String query= "SELECT T1.*\n"
					+ "FROM shows AS T1\n"
					+ "JOIN screens AS T2 ON T1.screen_id = T2.screen_id\n"
					+ "WHERE T2.theater_id = ? AND T1.movie_id = ?;";
		   smt = con.prepareStatement(query);
		   smt.setInt(1, theaterId);
		   smt.setInt(2, movId);
		   rs = smt.executeQuery();
		   Moviesdao movdao = new Moviesdao();
		   Screendao screendao = new Screendao();
		   while(rs.next()) {
				 Show obj =new Show();
				 obj.setShowId(rs.getInt("show_id"));
				 obj.setMovie(movdao.getMovieById(rs.getInt("movie_id")));
				 obj.setScreen(screendao.getScreensById(theaterId, rs.getInt("screen_id")));
				 obj.setShowDate(rs.getDate("show_date"));
				 obj.setShowTime(rs.getTime("show_time"));
				 shows.add(obj);
			 }
			 
		 }catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		return shows;
	}
	
	public Show getShowById(int id) {
		Show show  = new Show();
		Connection con = null;
		PreparedStatement smt = null;
		ResultSet rs =null;
		try {
			con = Dbutil.getConnection();
			String query = "select * from theaters where show_id =?";
			smt = con.prepareStatement(query);
			smt.setInt(1, id);
			rs = smt.executeQuery();
			Moviesdao movdao = new Moviesdao();
			Screendao screendao = new Screendao();
			if(rs.next()) {
				show.setShowId(rs.getInt("show_id"));
				show.setMovie(movdao.getMovieById(rs.getInt("move_id")));
				show.setScreen(screendao.getScreenByOnlyId(rs.getInt("screen_id")));
				show.setShowDate(rs.getDate("show_date"));
				show.setShowTime(rs.getTime("show_time"));
			 };
		
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return show;
	}
	
}
