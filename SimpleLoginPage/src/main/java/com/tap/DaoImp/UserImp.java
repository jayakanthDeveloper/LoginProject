package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.tap.Dao.UserDao;
import com.tap.model.User;

public class UserImp implements UserDao {
	
	private static  String URL = "jdbc:mysql://localhost:3306/simplelogin";
	private static String USERNAME = "root";
	private static String PASSWORD = "171204";
	
	private static String INSER_QUERY = "INSERT INTO `user`(`Name`,`UserName`,`Email`,`Password`,`PhoneNumber`) VALUES (?,?,?,?,?)";

	@Override
	public int addUser(User user) {
		// TODO Auto-generated method stub
		int res=0;
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement stmt = con.prepareStatement(INSER_QUERY);
			
			stmt.setString(1, user.getName());
			stmt.setString(2, user.getUserName());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getPassword());
			stmt.setString(5, user.getPhoneNumber());
			
			res = stmt.executeUpdate();
			return res;
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return res;
		
		
		
	}

	@Override
	public void updateUser(User user) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteUser(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public User getUser(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}

}
