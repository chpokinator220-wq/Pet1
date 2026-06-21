package com.roombooking.room_booking_api.repository;

import com.roombooking.room_booking_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Метод для поиска пользователя по email
    boolean existsByEmail(String email);
}