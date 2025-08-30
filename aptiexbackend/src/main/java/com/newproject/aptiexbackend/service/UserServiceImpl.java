package com.newproject.aptiexbackend.service;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.newproject.aptiexbackend.model.Role;
import com.newproject.aptiexbackend.model.User;
import com.newproject.aptiexbackend.repository.RoleRepository;
import com.newproject.aptiexbackend.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder encoder;

	public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder encoder) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.encoder = encoder;
	}

	@Override
	@Transactional
	public User createUser(String username, String email, String rawPassword, String... roleNames) {
		User u = new User();
		u.setUsername(username);
		u.setEmail(email);
		u.setPassword(encoder.encode(rawPassword));
		Set<Role> roles = Arrays.stream(roleNames)
				.map(rn -> roleRepository.findByName(rn).orElseGet(() -> roleRepository.save(new Role(rn))))
				.collect(Collectors.toSet());
		u.setRoles(roles);
		return userRepository.save(u);
	}

	@Override
	public User findByUsernameOrThrow(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User u = findByUsernameOrThrow(username);
		return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPassword(),
				u.getRoles().stream().map(r -> new SimpleGrantedAuthority(r.getName())).collect(Collectors.toList()));
	}
}
