package com.tap.Dao;

import java.util.List;

import com.tap.model.User;

public interface UserDao {
	
	public int addUser(User user);
	
	public void updateUser(User user);
	
	public void deleteUser(int id);
	
	public User getUser(int id);
	
	public List<User> getAllUser();

}
