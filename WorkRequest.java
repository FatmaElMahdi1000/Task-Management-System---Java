package TaskManagerProject;
import java.time.LocalDateTime;
import java.util.UUID;

class WorkRequest {
    private UUID requestId;
    private Employee employee;
    private String requestType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String reason;
    private String status;

    public WorkRequest(Employee employee, String requestType, LocalDateTime startTime, LocalDateTime endTime, String reason) {
        this.requestId = UUID.randomUUID();
        this.employee = employee;
        this.requestType = requestType.toUpperCase();
        this.startTime = startTime;
        this.endTime = endTime;
        this.reason = reason;
        this.status = "PENDING";
    }

    public UUID getRequestId() { return requestId; }
    public Employee getEmployee() { return employee; }
    public String getRequestType() { return requestType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}