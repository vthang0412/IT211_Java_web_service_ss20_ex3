package com.bai_03.repository;

import com.bai_03.entity.AppUser;
import com.bai_03.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    List<UserToken> findByUser(AppUser user);
}