package com.test.middleterm.repository;

import com.test.middleterm.model.Appointment;
import com.test.middleterm.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPatient(Patient patient);
}