package com.towkteam.app_ql_sanpham.config;

import com.towkteam.app_ql_sanpham.model.Account;
import com.towkteam.app_ql_sanpham.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

      @Autowired
      private AccountRepository accountRepository;

      @Override
      public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            Account account = accountRepository.findByLoginName(username)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
            return new CustomUserDetails(account);
      }
}
