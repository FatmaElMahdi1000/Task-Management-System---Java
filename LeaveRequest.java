package TaskManagerProject;

import java.time.LocalDate;
import java.util.UUID;

class LeaveRequest {
    private UUID leaveId;
    private Employee employee;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public LeaveRequest(Employee employee, String leaveType, LocalDate startDate, LocalDate endDate) {
        this.leaveId = UUID.randomUUID();
        this.employee = employee;
        this.leaveType = leaveType.toUpperCase();
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "PENDING";
    }

    public UUID getLeaveId() { return leaveId; }
    public Employee getEmployee() { return employee; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}