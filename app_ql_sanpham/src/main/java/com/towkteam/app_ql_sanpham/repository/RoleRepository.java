package com.towkteam.app_ql_sanpham.repository;

import com.towkteam.app_ql_sanpham.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
      Role findByName(String name);
}
