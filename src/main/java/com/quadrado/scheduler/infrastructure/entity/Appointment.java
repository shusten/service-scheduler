package com.quadrado.scheduler.infrastructure.entity;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long        id;

    private String      serviceType;
    private String      professional;
    private String      customerName;
    private String      customerPhone;

    private LocalDateTime       appointmentTime;
    private LocalDateTime       createdAt = LocalDateTime.now(ZoneOffset.UTC);
}
