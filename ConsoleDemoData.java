package com.univ.attendance.util;

import com.univ.attendance.business.AttendanceService;
import com.univ.attendance.data.AttendanceRepository;
import com.univ.attendance.data.StudentRepository;
import com.univ.attendance.model.Student;

import java.time.LocalDate;

/*
 Small helper to populate demo data programmatically
*/
public class ConsoleDemoData {
    public static AttendanceService createDemoService() {
        StudentRepository srepo = new StudentRepository();
        AttendanceRepository arepo = new AttendanceRepository();
        AttendanceService svc = new AttendanceService(srepo, arepo);

        Student s1 = new Student(101, "Ayşe Yılmaz", "Bilgisayar Mühendisliği");
        Student s2 = new Student(102, "Mehmet Demir", "Elektrik-Elektronik");
        s1.addTag("2025"); s2.addTag("2025");
        svc.addStudent(s1); svc.addStudent(s2);

        svc.markAttendance(101, LocalDate.now().minusDays(2), true);
        svc.markAttendance(101, LocalDate.now().minusDays(1), false);
        svc.markAttendance(102, LocalDate.now().minusDays(1), true);

        return svc;
    }
}
