package com.netflix.watchlist.repository;

import com.netflix.watchlist.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
