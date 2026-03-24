package com.test.middleterm.controller;

import com.test.middleterm.model.Doctor;
import com.test.middleterm.service.DepartmentService;
import com.test.middleterm.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/home")
    public String home(
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Doctor> doctorPage = doctorService.getDoctors(pageable);

        model.addAttribute("doctorPage", doctorPage);
        model.addAttribute("currentPage", page);

        return "doctor/home";
    }

    @GetMapping("/admin/doctor")
    public String adminList(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "doctor/admin-list";
    }

    // Show create form
    @GetMapping("/admin/doctor/create")
    public String showCreateForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "doctor/form";
    }

    // Show edit form
    @GetMapping("/admin/doctor/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        model.addAttribute("doctor", doctor);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "doctor/form";
    }
    // Create
    @PostMapping("/admin/doctor/create")
    public String createDoctor(@ModelAttribute Doctor doctor) {
        doctorService.createDoctor(doctor);
        return "redirect:/home";
    }

    // Update
    @PostMapping("/admin/doctor/edit/{id}")
    public String updateDoctor(@PathVariable Long id,
                               @ModelAttribute Doctor doctor) {
        doctorService.updateDoctor(id, doctor);
        return "redirect:/home";
    }

    // Delete
    @PostMapping("/admin/doctor/delete/{id}")
    public String deleteDoctor(@ModelAttribute Doctor doctor) {
        doctorService.deleteDoctor(doctor);
        return "redirect:/home";
    }
}