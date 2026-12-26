package com.generaltest.ds.proxy;

public class UserClientProxyTest {

	public static void main(String[] args) {
		
		User admin = new User("Alice",Role.ADMIN);
		User user = new User("John",Role.USER);
		User targetUser = new User("Senthil",Role.USER);
		UserService userService = new UserServiceImpl();
		UserService userPrxy = new UserProxyService(userService);
		userPrxy.users(admin, targetUser);
		userPrxy.deleteUser(admin, targetUser);
		System.out.println("*****************************");
		userPrxy.users(user, targetUser);
		userPrxy.deleteUser(user, targetUser);

	}

}
