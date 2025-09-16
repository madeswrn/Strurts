package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Movie;
import com.util.Dbutil;

public class Moviesdao {
	public List<Movie> getAllMovies(){
		List<Movie> movies = new ArrayList<>();
		Connection  con = null;
		PreparedStatement smt =null;
		ResultSet rs = null;
		try {
			con = Dbutil.getConnection();
			String query = "select * from movies";
			smt = con.prepareStatement(query);
			rs = smt.executeQuery();
			while(rs.next()) {
				Movie mov = new Movie();
				mov.setTitle(rs.getString("title"));
				mov.setDuration(rs.getInt("duration"));
				mov.setGenre(rs.getString("genere"));
				mov.setLanguage(rs.getString("language"));
				mov.setMovieId(rs.getInt("movie_id"));
				movies.add(mov);
			}
		}catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		return movies;
	}
	public Movie getMovieById(int id){
		Movie mov = new Movie();
		Connection  con = null;
		PreparedStatement smt =null;
		ResultSet rs = null;
		try {
			con = Dbutil.getConnection();
			String query = "select * from movies where movie_id=?";
			smt = con.prepareStatement(query);
			smt.setInt(1, id);
			rs = smt.executeQuery();
			if(rs.next()) {
				mov.setTitle(rs.getString("title"));
				mov.setDuration(rs.getInt("duration"));
				mov.setGenre(rs.getString("genere"));
				mov.setLanguage(rs.getString("language"));
				mov.setMovieId(rs.getInt("movie_id"));
				
			}
		}catch(Exception e) {
			 e.printStackTrace();
		 }finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
	            Dbutil.close(smt, con);
		 }
		return mov;
	}
}
/*
private int movieId;
private String title;
private String description;
private int duration; 
private String genre;
private String language;
*/