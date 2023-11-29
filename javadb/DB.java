package javadb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DB{
	public static void main(String args[]){
		try{
			String sqlSt = "";
			Class.forName("org.mariadb.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mariadb://localhost/jdbcExample","jdbctest","test");
			Statement st = con.createStatement();
			int m = st.executeUpdate(sqlSt);
			if (m==1){
				System.out.println("successfull");
			}
			else{
				System.out.println("Failed");
			}
		}catch(Exception e){
			System.out.println(e);
		}
	}
}
