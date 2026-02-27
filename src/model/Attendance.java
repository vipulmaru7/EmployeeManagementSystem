package model;

public class Attendance {

    private int empId;
    private String date;
    private String status;

    public Attendance(int empId, String date, String status) {
        this.empId = empId;
        this.date = date;
        this.status = status;
    }

    public int getEmpId() { return empId; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
}