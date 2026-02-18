package com.quadrado.scheduler.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.quadrado.scheduler.infrastructure.entity.Appointment;
import com.quadrado.scheduler.infrastructure.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;


    public Appointment saveAppointment(Appointment appointment){

        LocalDateTime appointmentTime   =   appointment.getAppointmentTime();
        LocalDateTime endTime           =   appointment.getAppointmentTime().plusHours(1);

        Appointment existingAppointment = appointmentRepository.findByServiceTypeAndAppointmentTimeBetween(
        appointment.getServiceType(),
        appointmentTime,
        endTime
        );

        if (Objects.nonNull(existingAppointment)) {
            throw new RuntimeException(
                "There is already an appointment scheduled for this time."
            );
        }

        return appointmentRepository.save(appointment);
    }


    public void deleteAppointment(LocalDateTime appointmentTime, String customerName) {
        appointmentRepository.deleteByAppointmentTimeAndCustomerName(appointmentTime, customerName);
    }


    public List<Appointment> getAppointmentsForDay(LocalDate date) {

        LocalDateTime dayStart  =   date.atStartOfDay();
        LocalDateTime dayEnd    =   date.atTime(23, 59, 59);

        return appointmentRepository.findByAppointmentTimeBetween(dayStart, dayEnd);
    }


    public Appointment updateAppointment(Appointment appointment, String customerName, LocalDateTime appointmentTime) {
        Appointment appointmentToUpdate = appointmentRepository.findByAppointmentTimeAndCustomerName(
            appointmentTime,
            customerName
        );

        if (Objects.isNull(appointmentToUpdate)) {
            throw new RuntimeException(
                "No appointment at this time."
            );
        }

        appointment.setId(appointmentToUpdate.getId());
        return appointmentRepository.save(appointment);
    }

}
