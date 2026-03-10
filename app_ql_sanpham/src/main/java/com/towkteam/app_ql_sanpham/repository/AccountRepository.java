package com.towkteam.app_ql_sanpham.repository;

import com.towkteam.app_ql_sanpham.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
      Optional<Account> findByLoginName(String loginName);
}
