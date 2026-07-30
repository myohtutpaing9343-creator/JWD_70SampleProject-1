package com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalTime;

import com.moedl.UserBean;

public class UserRepository {

	public int CreateUser(UserBean obj) {

		int i = 0;

		String sql = "insert into users (user_name,userid,gender) values(?,?,?)";

		try (Connection con = DBConnection.getConnection(); 
			PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {

			ps.setString(1, obj.getUsername());
			ps.setString(2, obj.getUserid());
			ps.setString(3, obj.getGender());
			
			i = ps.executeUpdate();

			if (i>0) {
				try (ResultSet rs = ps.getGeneratedKeys()){
					if(rs.next()) {
						i = rs.getInt(1);
					}
				} 
			}
			
		} catch (SQLException e) {
			System.out.println("create user error : " + e.getMessage());
		}

		return i;

	}
	
	public int CheckInUser(int userId) {

		int i = 0;

		String sql = "insert into attendance(user_id) values(?)";

		try (Connection con = DBConnection.getConnection(); 
			PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, userId);
			
			i = ps.executeUpdate();
			
		} catch (SQLException e) {
			System.out.println("check in user error : " + e.getMessage());
		}

		return i;

	}
	

	public int CheckOutUser(int userId) {

		int i = 0;

		String sql = "update attendance set check_out=? where user_id=?";

		try (Connection con = DBConnection.getConnection(); 
			PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setTime(1,Time.valueOf(LocalTime.now()));
			ps.setInt(2, userId);
			
			i = ps.executeUpdate();
			
		} catch (SQLException e) {
			System.out.println("check out user error : " + e.getMessage());
		}

		return i;
	}

	public int getUserRowsCount(){
		int i =0;
		
		String sql="select count(*)as user_count from users";
		try(Connection con =DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql);
			) {
			
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				i = rs.getInt("user_count");
			}
			
		} catch (SQLException e) {
			System.out.println("get user rows error"+ e.getMessage());
		}
		return i;		
	}
	
	public String getUserId(int id){
		
		String userId = null;
		String sql="select userid from users where id=?";
		try(Connection con =DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql);
			) {
			
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				userId = rs.getString("userid");
			}
			
		} catch (SQLException e) {
			System.out.println("get user id error"+ e.getMessage());
		}
		return userId;		
	}
	
public UserBean getByUserId(String userId){
		
		UserBean obj = null;
		
		String sql="select * from users where userid=?";
		try(Connection con =DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql);
			) {
			
			ps.setString(1, userId);
			
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				obj = new UserBean();
				obj.setId(rs.getInt("id"));
				obj.setUsername(rs.getString("user_name"));
				obj.setGender(rs.getString("gender"));
				obj.setUserid(rs.getString("userid"));
			}
			
		} catch (SQLException e) {
			System.out.println("get user error"+ e.getMessage());
		}
		return obj;		
	}

	
}
