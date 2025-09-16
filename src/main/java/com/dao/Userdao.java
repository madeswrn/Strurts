package com.dao;
import com.util.Dbutil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.model.User;


public class Userdao {
	
	public boolean userExist(String username ,String email) {
		Connection con=null;
		PreparedStatement smt=null;
		ResultSet rs = null;
		boolean exist=false;
		try {
			con = Dbutil.getConnection();
			String query = "select * from users where username=? && email=? ";
		    smt = con.prepareStatement(query);
			smt.setString(1, username);
			smt.setString(2, email); 
			rs = smt.executeQuery();
			exist =rs.next();
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			 Dbutil.close(smt, con);
		}
		return exist;
	}
	
	public boolean createUser(String username , String password ,String email ,String phone , String role) {
		boolean created =false;
		Connection con = null;
		PreparedStatement smt =null;
	
		try {
			con = Dbutil.getConnection();
			String query ="insert into users(username ,password,email,phone,role) values (? ,? ,? ,?,?)";
		    smt = con.prepareStatement(query);
			smt.setString(1, username);
			smt.setString(2, password);
			smt.setString(3, email);
			smt.setString(4, phone);
			smt.setString(5,role);
			int rs = smt.executeUpdate();
			if(rs>0) created=true;
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			Dbutil.close(smt, con);
		}
		return created;
	};
	
	public User findUserByEmail(String email) {
		Connection con=null;
		PreparedStatement smt =null;
		User user=null;
		ResultSet rs =null;
		try {
			con =Dbutil.getConnection();
			String query = "select * from users where email=?";
			smt = con.prepareStatement(query);
			smt.setString(1, email);
			smt.setString(1, email);
			rs = smt.executeQuery();
			if(rs.next()) {
				user = new User();
	            user.setUser_id(rs.getInt("user_id"));
	            user.setUsername(rs.getString("username"));
	            user.setPassword(rs.getString("password"));
	            user.setEmail(rs.getString("email"));
	            user.setPhone(rs.getString("phone"));
	            user.setRole(rs.getString("role"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return user;
	}
	public User getUserById(int id) {
		Connection con=null;
		PreparedStatement smt =null;
		User user=null;
		ResultSet rs =null;
		try {
			con =Dbutil.getConnection();
			String query = "select * from users where user_id=?";
			smt = con.prepareStatement(query);
			smt.setInt(1, id);
			rs = smt.executeQuery();
			if(rs.next()) {
				user = new User();
	            user.setUser_id(rs.getInt("user_id"));
	            user.setUsername(rs.getString("username"));
	            user.setPassword(rs.getString("password"));
	            user.setEmail(rs.getString("email"));
	            user.setPhone(rs.getString("phone"));
	            user.setRole(rs.getString("role"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			 try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
			Dbutil.close(smt, con);
		}
		return user;
	}
	
}
