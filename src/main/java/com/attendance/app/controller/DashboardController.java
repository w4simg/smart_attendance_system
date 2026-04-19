package com.attendance.app.controller;

import com.attendance.app.service.AttendanceService;
import com.attendance.app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private AttendanceService attendanceService;

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalStudents", studentService.getCount());
        model.addAttribute("presentToday", attendanceService.getPresentToday());
        model.addAttribute("absentToday", attendanceService.getAbsentToday());
        return "dashboard";
    }
}
