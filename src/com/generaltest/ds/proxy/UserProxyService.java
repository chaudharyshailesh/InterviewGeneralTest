package com.generaltest.ds.proxy;

public class UserProxyService implements UserService{
	
	private final UserService userService;

	public UserProxyService(UserService userService) {
		this.userService = userService;
	}

	@Override
	public void users(User caller, User target) {
		userService.users(caller, target);
		
	}

	@Override
	public void deleteUser(User caller, User target) {
		if(caller.getRole()==Role.ADMIN || caller.getName().equals(target.getName())) {
		userService.deleteUser(caller, target);
		}else {
			System.out.println(caller.getName() +" is not authorized to detlete this user : "+target.getName());
		}
		
	}
	

}
