package service;

import model.Leave;
import repository.LeaveRepository;

public class LeaveService {

    private LeaveRepository repo = new LeaveRepository();

    public void applyLeave(Leave leave) {
        repo.applyLeave(leave);
        System.out.println("Leave Applied!");
    }

    public void viewLeaves() {
        for(Leave l : repo.getAll()) {
            System.out.println("EmpID: "+l.getEmpId()+" Days: "+l.getDays());
        }
    }
}