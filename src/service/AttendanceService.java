package service;

import model.Attendance;
import repository.AttendanceRepository;

public class AttendanceService {

    private AttendanceRepository repo = new AttendanceRepository();

    public void markAttendance(Attendance att) {
        repo.markAttendance(att);
        System.out.println("Attendance Marked!");
    }

    public void viewAttendance() {
        for(Attendance a : repo.getAll()) {
            System.out.println("EmpID: "+a.getEmpId()+" Date: "+a.getDate()+" Status: "+a.getStatus());
        }
    }
}