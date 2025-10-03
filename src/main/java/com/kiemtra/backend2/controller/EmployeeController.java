package com.kiemtra.backend2.controller;

import com.kiemtra.backend2.model.Employee;
import com.kiemtra.backend2.service.department.IDepartmentService;
import com.kiemtra.backend2.service.employee.IEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private IEmployeeService employeeService;
    @Autowired
    private IDepartmentService departmentService;

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.findAll());
        model.addAttribute("departments",departmentService.findAll());
        return "/list";
    }

    @GetMapping("/sort/age")
    public String listEmployeesSortedByAge(Model model) {
        model.addAttribute("employees", employeeService.findAllSortedByAge());
        return "/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments",departmentService.findAll());
        return "/form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        try {
            boolean isNew = (employee.getIdEmployee() == null);
            employeeService.save(employee);
            if (isNew) {
                redirectAttributes.addFlashAttribute("successMessage", "Thêm nhân viên thành công!");
            } else {
                redirectAttributes.addFlashAttribute("successMessage", "Cập nhật nhân viên thành công!");
            }
            return "redirect:/employees";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Lưu nhân viên thất bại. Vui lòng thử lại!");
            model.addAttribute("departments", departmentService.findAll());
            return "/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        employeeService.findById(id).ifPresent(employee -> model.addAttribute("employee", employee));
        model.addAttribute("departments",departmentService.findAll());
        return "/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            employeeService.remote(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xoá nhân viên thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Xoá nhân viên thất bại!");
        }
        return "redirect:/employees";
    }
    @GetMapping("/{id}")
    public String detailEmployee(@PathVariable Long id, Model model) {
        Employee employee = employeeService.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentService.findAll());
        return "/detail";
    }
}
