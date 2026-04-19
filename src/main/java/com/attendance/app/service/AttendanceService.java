package com.attendance.app.service;

import com.attendance.app.model.Attendance;
import com.attendance.app.model.Student;
import com.attendance.app.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public void markAttendance(Student student, String status) {
        LocalDate today = LocalDate.now();
        Optional<Attendance> existing = attendanceRepository.findByStudentAndAttendanceDate(student, today);
        
        Attendance attendance;
        if (existing.isPresent()) {
            attendance = existing.get();
        } else {
            attendance = new Attendance();
            attendance.setStudent(student);
            attendance.setAttendanceDate(today);
        }
        attendance.setStatus(status);
        attendanceRepository.save(attendance);
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByAttendanceDate(date);
    }

    public List<Attendance> getAttendanceByStudent(Student student) {
        return attendanceRepository.findByStudent(student);
    }

    public long getPresentToday() {
        return attendanceRepository.countByAttendanceDateAndStatus(LocalDate.now(), "Present");
    }

    public long getAbsentToday() {
        return attendanceRepository.countByAttendanceDateAndStatus(LocalDate.now(), "Absent");
    }
}
