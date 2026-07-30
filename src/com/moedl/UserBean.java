package com.moedl;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserBean {
	
	private int id;
	private String username;
	private String gender;
	private String userid;
	
	
	public UserBean(String username, String gender,String userId) {
		super();
		this.username = username;
		this.gender = gender;
		this.userid=userId;
	}

}
