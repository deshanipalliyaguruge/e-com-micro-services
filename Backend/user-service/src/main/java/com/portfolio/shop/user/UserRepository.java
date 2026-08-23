package com.portfolio.shop.user;
import java.util.Optional; import org.springframework.data.jpa.repository.JpaRepository;
interface UserRepository extends JpaRepository<UserAccount,Long>{ Optional<UserAccount> findByEmail(String email); boolean existsByEmail(String email); }
