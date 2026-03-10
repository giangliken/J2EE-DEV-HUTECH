package com.towkteam.app_ql_sanpham.config;

import com.towkteam.app_ql_sanpham.model.Account;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {

      private Account account;

      public CustomUserDetails(Account account) {
            this.account = account;
      }

      @Override
      public Collection<? extends GrantedAuthority> getAuthorities() {
            return account.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                        .collect(Collectors.toList());
      }

      @Override
      public String getPassword() {
            return account.getPassword();
      }

      @Override
      public String getUsername() {
            return account.getLoginName();
      }

      @Override
      public boolean isAccountNonExpired() {
            return true;
      }

      @Override
      public boolean isAccountNonLocked() {
            return true;
      }

      @Override
      public boolean isCredentialsNonExpired() {
            return true;
      }

      @Override
      public boolean isEnabled() {
            return true;
      }
}
