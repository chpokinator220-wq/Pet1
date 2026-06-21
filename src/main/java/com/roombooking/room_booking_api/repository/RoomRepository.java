package com.roombooking.room_booking_api.repository;

import com.roombooking.room_booking_api.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    // Метод для поиска комнаты по имени
    boolean existsByName(String name);
}