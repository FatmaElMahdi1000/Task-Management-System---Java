package TaskManagerProject;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

// starting with "User Entity" then building "The Class Functionality or Service"
//Considering the Employee and the USER the same Thing.
public class Employee {

    private UUID empID;
    private String empName;
    private String empEmail;
    private String empPassword;
    private LocalDateTime createdAt;
    private String EmployeeRole; //will get a copy of only a single employee type from: Admin class

    private List<Task> tasks = new ArrayList<>();

    public Employee() {

    }

    public Employee(String name, String email, String empPassword,String EmployeeRole) {
        this.empName = name;
        this.empEmail = email;
        this.empPassword = empPassword;
        this.EmployeeRole = EmployeeRole;
        this.empID = UUID.randomUUID(); //Automatically generated
        this.createdAt = LocalDateTime.now();   //Automatically generated
    }

    // Getters and Setters
    public UUID getEmpID() { return empID; }
    public String getEmpName() { return empName; }
    public List<Task> getTasks() { return tasks; }

    public String getEmployeeRole() {
        return EmployeeRole;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpEmail() {
        return empEmail;
    }

    public void setEmpEmail(String empEmail) {
        this.empEmail = empEmail;
    }

    public String getEmpPassword() {
        return this.empPassword;
    }

    public void setEmpPassword(String empPassword) {
        this.empPassword = empPassword;
    }
}


