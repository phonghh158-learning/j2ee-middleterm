package com.test.middleterm.controller;

import com.test.middleterm.constant.RoleName;
import com.test.middleterm.model.Patient;
import com.test.middleterm.model.Role;
import com.test.middleterm.repository.RoleRepository;
import com.test.middleterm.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient/register";
    }

    @PostMapping("/register")
    public String registerPatient(@ModelAttribute("patient") Patient patient) {

        // encode password
        patient.setPassword(passwordEncoder.encode(patient.getPassword()));

        // lấy role PATIENT
        Role role = roleRepository.findByName(RoleName.PATIENT).orElseThrow();

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        patient.setRoles(roles);

        patientService.registerPatient(patient);

        return "redirect:/login";
    }
}