package model;

public class Leave {

    private int empId;
    private int days;

    public Leave(int empId, int days) {
        this.empId = empId;
        this.days = days;
    }

    public int getEmpId() { return empId; }
    public int getDays() { return days; }
}