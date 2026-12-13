package com.example.seguridad.base;

/*@Configuration
@EnableMethodSecurity
public class InMemorySecurityConfig {

  @Bean
  public CustomUserDetailsService userDetails() {
    InMemoryUserDetailsManager userDetailsManager =
        new InMemoryUserDetailsManager();

    UserDetails admin = User.builder()
        .username("admin")
        .password("{noop}admin")
        .roles("ADMIN")
        .build();

    UserDetails user = User.builder()
        .username("user")
        .password("{noop}user")
        .roles("USER")
        .build();

    userDetailsManager.createUser(admin);
    userDetailsManager.createUser(user);

    return userDetailsManager;
  }

}
*/