package com.attendance.app.controller;

import com.attendance.app.model.Attendance;
import com.attendance.app.model.Student;
import com.attendance.app.service.AttendanceService;
import com.attendance.app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentService studentService;

    @GetMapping
    public String viewAttendance(@RequestParam(value = "date", required = false) 
                                 @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                 @RequestParam(value = "studentId", required = false) Long studentId,
                                 Model model) {
        
        if (date != null) {
            model.addAttribute("records", attendanceService.getAttendanceByDate(date));
            model.addAttribute("selectedDate", date);
        } else if (studentId != null) {
            Student student = studentService.getStudentById(studentId);
            if (student != null) {
                model.addAttribute("records", attendanceService.getAttendanceByStudent(student));
                model.addAttribute("selectedStudent", student);
            }
        } else {
            model.addAttribute("records", java.util.Collections.emptyList());
        }
        
        model.addAttribute("students", studentService.getAllStudents());
        return "attendance";
    }

    @PostMapping("/mark")
    public String markAttendance(@RequestParam("studentId") Long studentId,
                                 @RequestParam("status") String status) {
        Student student = studentService.getStudentById(studentId);
        if (student != null) {
            attendanceService.markAttendance(student, status);
        }
        return "redirect:/attendance";
    }
}
