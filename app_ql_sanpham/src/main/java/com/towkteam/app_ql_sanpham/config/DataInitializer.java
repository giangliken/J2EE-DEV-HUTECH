package com.towkteam.app_ql_sanpham.config;

import com.towkteam.app_ql_sanpham.model.Account;
import com.towkteam.app_ql_sanpham.model.Role;
import com.towkteam.app_ql_sanpham.repository.AccountRepository;
import com.towkteam.app_ql_sanpham.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

      @Bean
      public CommandLineRunner initData(RoleRepository roleRepository, AccountRepository accountRepository,
                  PasswordEncoder passwordEncoder) {
            return args -> {
                  Role adminRole = roleRepository.findByName("ADMIN");
                  if (adminRole == null) {
                        adminRole = new Role("ADMIN");
                        roleRepository.save(adminRole);
                  }

                  Role userRole = roleRepository.findByName("USER");
                  if (userRole == null) {
                        userRole = new Role("USER");
                        roleRepository.save(userRole);
                  }

                  if (accountRepository.findByLoginName("admin").isEmpty()) {
                        Account admin = new Account("admin", passwordEncoder.encode("admin"));
                        admin.getRoles().add(adminRole);
                        accountRepository.save(admin);
                  }

                  if (accountRepository.findByLoginName("user").isEmpty()) {
                        Account user = new Account("user", passwordEncoder.encode("123"));
                        user.getRoles().add(userRole);
                        accountRepository.save(user);
                  }
            };
      }
}
