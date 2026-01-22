package com.lab.oauth.authserver.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UserConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {

        UserDetails hrUser = User.builder()
                .username("hr-user")
                .password(encoder.encode("hr123"))
                .authorities("SCOPE_hr")
                .build();

        UserDetails financeUser = User.builder()
                .username("finance-user")
                .password(encoder.encode("finance123"))
                .authorities("SCOPE_finance")
                .build();

        return new InMemoryUserDetailsManager(hrUser, financeUser);
    }
}
