package TaskManagerProject;

import java.time.LocalDateTime;
import java.util.UUID;

class TimeCard {
    private UUID cardId;
    private Employee employee;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    public TimeCard(Employee employee) {
        this.cardId = UUID.randomUUID();
        this.employee = employee;
        this.checkInTime = LocalDateTime.now();
    }

    public UUID getCardId() { return cardId; }
    public Employee getEmployee() { return employee; }
    public LocalDateTime getCheckInTime() { return checkInTime; }
    public LocalDateTime getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(LocalDateTime checkOutTime) { this.checkOutTime = checkOutTime; }
}