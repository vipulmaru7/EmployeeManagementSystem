package repository;

import model.Attendance;
import java.util.*;

public class AttendanceRepository {

    private List<Attendance> attendanceList = new ArrayList<>();

    public void markAttendance(Attendance att) {
        attendanceList.add(att);
    }

    public List<Attendance> getAll() {
        return attendanceList;
    }
}