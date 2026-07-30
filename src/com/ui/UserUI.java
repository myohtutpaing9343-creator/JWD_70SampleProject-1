package com.ui;

import java.util.Scanner;

import com.moedl.UserBean;
import com.repository.UserRepository;

public class UserUI {
	
	UserRepository userRepo;
	Scanner scan = new Scanner(System.in);
	
	public void showMessage() {
		System.out.println("----------Welcome------------");
		System.out.println("1. Create Accunt\n2. login");
		System.out.println();
		System.out.println();
		System.out.println("Choose Option : ");
		int option = scan.nextInt();
		
		switch(option) {
		case 1 : createUser();break;
		case 2 : loginUser();break;
		default : System.out.println("Exist System");
		}
	}
	
	//in midterm hmar no user found ဆို create user 
			//in error message 
//			if (!id.startsWith("USR_")) {
//		        System.out.println("Invalid User ID! User ID must start with USR_");
//		        return;
//		    }
	
	public void loginUser() {
		
		System.out.println("Enter Id(USR_) : ");
		String id = scan.next();
		userRepo = new UserRepository();
		UserBean obj =  userRepo.getByUserId(id);
		
		if (obj ==null) {
			System.out.println("NO User Found!");
		}else {
			int i = userRepo.CheckInUser(obj.getId());
			if(i > 0) {
				System.out.println("Welcome "+obj.getUsername());
			}else {
				System.out.println("Already login!... \nLogout(3)");
				int option = scan.nextInt();
				switch(option) {
				case 3 : userRepo.CheckOutUser(obj.getId());
				showMessage();
				break;
				default:
				System.out.println("");
				
				}
			}
		}
			
	}
	
	
	public void createUser() {
		
		System.out.println("Enter Name :");
		String name = scan.nextLine();
		
		System.out.println("Enter gender :");
		String gender = scan.nextLine();
		
		UserBean user = new UserBean(name,gender,getUserId());
		userRepo = new UserRepository();
		int userId = userRepo.CreateUser(user);
		String id = userRepo.getUserId(userId);
		System.out.println("Create Successfully!");
		System.out.println("Your ID : " +id);
		
	}

	public String getUserId() {
		int rows = 0;
		userRepo = new UserRepository();
		rows = userRepo.getUserRowsCount();
		if (rows != 0) {
			return "USR" + (rows + 1);
		} else {
			return "USR1";
		}

	}

}
