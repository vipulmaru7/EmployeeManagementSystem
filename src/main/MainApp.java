package main;

import model.Employee;
import model.Attendance;
import model.Leave;

import service.EmployeeService;
import service.AttendanceService;
import service.LeaveService;

import util.MenuUtil;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService employeeService = new EmployeeService();
        AttendanceService attendanceService = new AttendanceService();
        LeaveService leaveService = new LeaveService();

        while(true) {

            MenuUtil.showMenu();
            int choice = sc.nextInt();

            switch(choice) {

                // ADD EMPLOYEE
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    employeeService.addEmployee(new Employee(id,name,dept,salary));
                    break;

                // VIEW EMPLOYEES
                case 2:
                    employeeService.viewEmployees();
                    break;

                // SEARCH EMPLOYEE
                case 3:
                    System.out.print("Enter Employee ID to Search: ");
                    employeeService.searchEmployee(sc.nextInt());
                    break;

                // DELETE EMPLOYEE
                case 4:
                    System.out.print("Enter Employee ID to Delete: ");
                    employeeService.deleteEmployee(sc.nextInt());
                    break;

                // MARK ATTENDANCE
                case 5:
                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Status (Present/Absent): ");
                    String status = sc.nextLine();

                    attendanceService.markAttendance(new Attendance(empId,date,status));
                    break;

                // APPLY LEAVE
                case 6:
                    System.out.print("Enter Employee ID: ");
                    int leaveId = sc.nextInt();

                    System.out.print("Enter Leave Days: ");
                    int days = sc.nextInt();

                    leaveService.applyLeave(new Leave(leaveId,days));
                    break;

                // EXIT
                case 7:
                    System.out.println("Exiting System...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}