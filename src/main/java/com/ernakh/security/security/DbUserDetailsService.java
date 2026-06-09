/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.security;

import com.ernakh.security.user.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.stereotype.Service;
@Service
public class DbUserDetailsService implements UserDetailsService {
private final UserRepository repo;
public DbUserDetailsService(UserRepository repo) { this.repo = repo; }
@Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
var user = repo.findByUsername(username)
.orElseThrow(() -> new UsernameNotFoundException("User not found"));
UserBuilder builder = User.builder()
.username(user.getUsername())
.password(user.getPassword())
.roles(user.getRole().name()); // vira ROLE_USER / ROLE_ADMIN
return builder.build();
}
}