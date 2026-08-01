package kh.edu.paragoniu.erp.controller;

import kh.edu.paragoniu.erp.entity.Department;
import kh.edu.paragoniu.erp.service.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/")
    public String toTest() {
        return "index";
    }

    @GetMapping("/add_department")
    public String addDepartmentForm(Model model) {
        model.addAttribute("department", new Department());
        return "add_department";
    }

    @PostMapping("/add_department")
    public String addDepartment(@ModelAttribute("department") Department department, Model model) {
        departmentService.addDepartment(department);
        model.addAttribute("message", "Department added successfully!");
        return "redirect:/all_department";
    }

    @GetMapping("/all_department")
    public String allDepartment(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "all_department";
    }

    @GetMapping("/show_department/{id}")
    public String showDepartment(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("department", departmentService.getDepartmentById(id));
        return "show_department";
    }

    @GetMapping("/edit_department/{id}")
    public String editDepartment(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("department", departmentService.getDepartmentById(id));
        return "edit_department";
    }

    @PostMapping("/edit_department/{id}")
    public String editDepartment(@PathVariable("id") Integer id, @ModelAttribute("department") Department department) {
        departmentService.updateDepartment(id, department);
        return "redirect:/all_department";
    }

    @PostMapping("/delete_department/{id}")
    public String deleteDepartment(@PathVariable("id") Integer id) {
        departmentService.deleteDepartment(id);
        return "redirect:/all_department";
    }
}
