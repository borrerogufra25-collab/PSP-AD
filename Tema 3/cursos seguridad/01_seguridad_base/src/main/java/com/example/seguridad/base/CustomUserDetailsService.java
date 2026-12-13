package com.example.seguridad.base;

import jakarta.annotation.PostConstruct;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return userRepository.findByUsername(username)
        .orElseThrow(
            () -> new UsernameNotFoundException("Usuario no encontrado con usuario: " + username));
  }

  @PostConstruct
  public void init() {
    User admin = User.builder()
        .username("admin")
        .password("{noop}admin")
        .build();

    User user = User.builder()
        .username("user")
        .password("{noop}user")
        .build();

    userRepository.saveAll(List.of(user, admin));
  }


}
