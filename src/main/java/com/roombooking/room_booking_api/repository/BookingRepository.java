package com.roombooking.room_booking_api.repository;

import com.roombooking.room_booking_api.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Получить все брони для конкретной комнаты
    List<Booking> findByRoomId(Long roomId);

    // Получить все брони для конкретного пользователя
    List<Booking> findByUserId(Long userId);

    // Проверить, есть ли пересечение бронирований
    // Это ключевой метод для проверки доступности комнаты!
    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId AND b.startTime < :endTime AND b.endTime > :startTime")
    List<Booking> findOverlappingBookings(
            @Param("roomId") Long roomId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}