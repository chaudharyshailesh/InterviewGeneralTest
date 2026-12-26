package com.generaltest.ds.proxy;

public interface UserService {
	
	void users(User caller, User target);
	void deleteUser(User caller, User target);

}
