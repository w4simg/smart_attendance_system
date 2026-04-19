package com.attendance.app.repository;

import com.attendance.app.model.Attendance;
import com.attendance.app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByAttendanceDate(LocalDate date);
    List<Attendance> findByStudent(Student student);
    Optional<Attendance> findByStudentAndAttendanceDate(Student student, LocalDate date);
    
    long countByAttendanceDateAndStatus(LocalDate date, String status);
}
