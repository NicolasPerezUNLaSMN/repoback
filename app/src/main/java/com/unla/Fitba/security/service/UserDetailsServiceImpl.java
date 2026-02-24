package com.unla.Fitba.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.unla.Fitba.entities.User;
import com.unla.Fitba.security.entities.UserSecurity;
import com.unla.Fitba.services.IUserService;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	@Autowired
	IUserService iUserService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = iUserService.findByUsername(username).get();
		return UserSecurity.build(user);
	}
}
