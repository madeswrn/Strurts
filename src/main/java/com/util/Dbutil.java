package com.util;
import java.sql.*;

import com.mysql.cj.protocol.Resultset;

public class Dbutil {
	
	private static final String url ="jdbc:mysql://localhost:3306/ticketbookingsys";
	private static final String  user="root";
	private static final String password ="Mad21@sql";
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	};
	
	public static Connection getConnection() throws Exception{
		Connection con = DriverManager.getConnection(url,user,password);
		return con;
	};
	
	public static void close(Statement smt , Connection con) {
		try {
			if(smt!=null) {
				smt.close();
			}
			if(con!=null) {
				con.close();
			}
		}catch(Exception e) {
			e.printStackTrace();
		};
		
	}
}
