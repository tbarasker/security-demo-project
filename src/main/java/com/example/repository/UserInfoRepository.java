package com.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.entity.UserInfo;

public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {

    @Query(value = "select * from userinfo where username = :username", nativeQuery = true)
    Optional<UserInfo> findByUsername(String username);
}
