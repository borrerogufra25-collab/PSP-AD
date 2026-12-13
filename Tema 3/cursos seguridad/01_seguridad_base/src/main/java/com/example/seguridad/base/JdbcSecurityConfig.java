package com.example.seguridad.base;

/*@Configuration
@EnableMethodSecurity
public class JdbcSecurityConfig {


  @Bean
  public JdbcUserDetailsManager jdbcUserDetailsManager() {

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

    JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource());

    users.createUser(admin);
    users.createUser(user);

    return users;
  }


  @Bean
  DataSource dataSource() {
    return new EmbeddedDatabaseBuilder()
        .setType(EmbeddedDatabaseType.H2)
        .addScript(JdbcDaoImpl.DEFAULT_USER_SCHEMA_DDL_LOCATION)
        .build();
  }

}*/
