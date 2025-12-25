package managementparent.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import managementparent.entity.Parent;

public class PrarentService {
	private static Scanner sc=new Scanner(System.in);
	private static String url="jdbc:postgresql://localhost:5432/schoolmanagement";
	private static String user="postgres";
	private static String password="123";
	private static Connection connection;
	public PrarentService() {
		System.out.println("object created");
	}
		static {
			try {
				Class.forName("org.postgresql.Driver");
				System.out.println("driver loaded");
				 connection=DriverManager.getConnection(url, user, password);
				System.out.println("connection established");
			}catch (ClassNotFoundException e) {
				e.printStackTrace();
			}catch (SQLException e) {
				e.printStackTrace();
  }
		}
	public int save(Parent parent)	{
		int res=0;
		String sql="INSERT into parent values(?,?,?,?.?)";
		try {
		PreparedStatement pstm	=connection.prepareStatement(sql);
	    pstm.setInt(1, parent.getId());
		pstm.setString(2, parent.getName());
		 pstm.setInt(3, parent.getAge());
		pstm.setString(4, parent.getAddress());
		pstm.setDouble(5, parent.getPhno());
		res=pstm.executeUpdate();
		}catch (SQLException e) {
		e.printStackTrace();
	}
		return res;
	}
	public int update(String name,int id)	{
		int res=0;
		String sql="UPDATE parent set name=? where id=?";
		try {
		PreparedStatement pstm	=connection.prepareStatement(sql);
		pstm.setString(1, name);
		pstm.setInt(2, id);
		
		
		res=pstm.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public int delete(int id)	{
		int res=0;
		String sql="delete from parent where id=?";
		try {
		PreparedStatement pstm=connection.prepareStatement(sql);
	    pstm.setInt(1, id);
		
		res=pstm.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public List<Parent> fetchall1()	{
		List<Parent> list=new ArrayList<>();
		String sql="select*from parent info";
		try {
		Statement stmt	=connection.createStatement();
	    ResultSet resultSet=stmt.executeQuery(sql);
	    while(resultSet.next()) {
	    	list.add(new Parent(resultSet.getInt(1),resultSet.getString(2),resultSet.getInt(3),resultSet.getString(4),resultSet.getDouble(5)));
	    }
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public void exit(){
	{
		try {
			connection.close();
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}


	}


}


