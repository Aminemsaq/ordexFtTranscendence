package com.ordex.backend.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ordex.backend.common.entity.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

}
