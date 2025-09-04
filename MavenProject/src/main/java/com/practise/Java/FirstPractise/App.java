package com.practise.Java.FirstPractise;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Hello world!
 */
//In GOOGlE for any repositorys we can search for MAven Repository.
public class App {
    public static void main(String[] args) {
        System.out.println("Hello This is First Practise Maven Project Using JDBC Bath Updates Topics !");
        Connection con =null;
        PreparedStatement ptsmt = null;
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	con =DriverManager.getConnection("jdbc:mysql://localhost:3306/june?user=root&password=system");
        	String sql = "insert into batches values(?,?,?)";
        	ptsmt = con.prepareStatement(sql);
        	
        	ptsmt.setInt(1, 5);
			ptsmt.setString(2, "amar");
			ptsmt.setInt(3, 34);
			ptsmt.addBatch();

			ptsmt.setInt(1, 6);
			ptsmt.setString(2,"manav" );
			ptsmt.setInt(3, 34);
			ptsmt.addBatch();

			ptsmt.setInt(1, 7);
			ptsmt.setString(2, "veerwan");
			ptsmt.setInt(3,65 );
			ptsmt.addBatch();
			con.setAutoCommit(false);
			
			int [] result = ptsmt.executeBatch();
			con.commit();
			for(int i =0;i<result.length;i++) {
				System.out.println(i +1 +" rows effected " +  result[i]);
			}
      
        	
        }catch(SQLException  | ClassNotFoundException e1) {
        	e1.printStackTrace();
        	try {
        		if(con!=null) {
        			con.rollback();
        		}
        	}catch(Exception  e) {
        		e.printStackTrace();
        	}
        }finally {
        	try {
        		if(ptsmt != null) {
        			ptsmt.close();
        		}
        		if(con != null) {
        			con.close();
        		}
        	}
        	catch(Exception e) {
        		e.printStackTrace();
        	}
        	System.out.println("Closed ALl Resources.");
        }
        
    }
}
