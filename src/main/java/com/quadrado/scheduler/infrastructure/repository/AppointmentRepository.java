package com.quadrado.scheduler.infrastructure.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quadrado.scheduler.infrastructure.entity.Appointment;

import jakarta.transaction.Transactional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    Appointment findByServiceTypeAndAppointmentTimeBetween(
        String          serviceType,
        LocalDateTime   appointmentTimeStart,
        LocalDateTime   appointmentTimeEnd
    );

    @Transactional
    void deleteByAppointmentTimeAndCustomerName(LocalDateTime appointmentTime, String customerName);

    List<Appointment> findByAppointmentTimeBetween(LocalDateTime appointmentTimeStart, LocalDateTime appointmentTimeEnd);

    Appointment findByAppointmentTimeAndCustomerName(LocalDateTime appointmentTime, String customerName);
}
