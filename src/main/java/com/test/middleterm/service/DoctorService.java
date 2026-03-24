package com.test.middleterm.service;

import com.test.middleterm.model.Department;
import com.test.middleterm.model.Doctor;
import com.test.middleterm.repository.DepartmentRepository;
import com.test.middleterm.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // GET ALL
    public Page<Doctor> getDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    //GET ONE
    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("Doctor not found with id: " + id));
    }

    // CREATE
    public Doctor createDoctor(Doctor doctor) {
        Long departmentId = doctor.getDepartment().getId();

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        doctor.setDepartment(department);
        doctorRepository.save(doctor);

        return doctor;
    }

    // UPDATE
    public Doctor updateDoctor(Long id, Doctor doctorRequest) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));

        Long departmentId = doctorRequest.getDepartment().getId();

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        doctor.setName(doctorRequest.getName());
        doctor.setImage(doctorRequest.getImage());
        doctor.setSpecialty(doctorRequest.getSpecialty());
        doctor.setDepartment(department);

        doctorRepository.save(doctor);

        return doctor;
    }

    // DELETE
    public void deleteDoctor(Doctor doctor) {
        doctorRepository.delete(doctor);
    }
}
