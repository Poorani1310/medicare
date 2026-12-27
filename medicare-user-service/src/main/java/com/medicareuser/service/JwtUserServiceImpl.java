package com.medicareuser.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;

import com.medicareuser.model.JwtUser;

import lombok.RequiredArgsConstructor;
import userRepository.IJwtUserRepository;

@Service
@RequiredArgsConstructor
public class JwtUserServiceImpl implements UserDetailsManager {
	private final IJwtUserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// call the custom queryand get the jwtuser
		JwtUser jwtuser = userRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("username not found"));
		System.out.println(jwtuser);
		// get all details
		String nusername = jwtuser.getUsername();
		String password = jwtuser.getPassword();
		Set<GrantedAuthority> authorities = jwtuser.getRoles().stream().map(role -> new SimpleGrantedAuthority(role))
				.collect(Collectors.toSet());
		// Collection<GrantedAuthority> authorities = (Collection<GrantedAuthority>)
		// jwtuser.getAuthorities();
		// create a userdetails ref = User object (builtin User object)
		UserDetails userdetails = new User(nusername, password, authorities);
		System.out.println(userdetails);
		System.out.println(authorities);
		return userdetails;
	}

	@Override
	public void createUser(UserDetails user) {
		userRepository.save((JwtUser) user);
	}

	@Override
	public void updateUser(UserDetails user) {
		userRepository.save((JwtUser) user);
	}

	@Override
	public void deleteUser(String username) {
		// returns the jwtUser object
		JwtUser jwtUser = userRepository.findByUsername(username)
										.orElseThrow(() -> new UsernameNotFoundException("username not found"));
		// call the built in method
		userRepository.deleteById(jwtUser.getUserId());
	}

	@Override
	public void changePassword(String oldPassword, String newPassword) 
	{

	}

	@Override
	public boolean userExists(String username) 
	{
		return false;
	}

}
