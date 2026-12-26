package com.generaltest.ds.proxy;

public class UserServiceImpl implements UserService {

	@Override
	public void users(User caller, User target) {
		System.out.println(caller.getName() +" is calling get user : "+target.getName());
		
	}

	@Override
	public void deleteUser(User caller, User target) {
		System.out.println(caller.getName() + " is deleted user : "+target.getName());
	}
}
