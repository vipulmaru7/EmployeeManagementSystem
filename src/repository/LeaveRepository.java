package repository;

import model.Leave;
import java.util.*;

public class LeaveRepository {

    private List<Leave> leaveList = new ArrayList<>();

    public void applyLeave(Leave leave) {
        leaveList.add(leave);
    }

    public List<Leave> getAll() {
        return leaveList;
    }
}