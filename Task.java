package TaskManagerProject;
import java.time.LocalDateTime;
import java.util.UUID;


//The relationship between Employee and Task is a
// bidirectional association (one-to-many).
// Employee maintains a list of tasks,
// and each task references its assigned employee.
// There is no lifecycle dependency, so this is not composition.
// It is closest to aggregation, but technically it is a bidirectional
// association in the object model.

//ENTITY CLASS: (Task Module a) Task Page):
//Note:UUID data type; makes the IDs unique across different systems, can be
public class Task {

    private UUID TaskCode; //taskid
    private String Taskdescription;
    private String TaskTitle;

    //Connecting this class with the other classes Employee / Project
    private Employee TaskAssignedEmp;

    private Project TaskProject;

    // Status & Priority
    private String taskPhase;         // From your TaskPhases list (PENDING for ex)
    private String priority;          //   LOW, MEDIUM, HIGH

    //MetaData
    private String CreatorName;
                   //Review
    LocalDateTime StartDate;
    LocalDateTime EndDate;
    private int estimationHours;

    // Constructor
    //Employee TaskAssignedEmp: Association relationship since Employee object got passed
    //as a parameter to the "Task" constructor.
    public Task(String TaskTitle, String Taskdescription, Employee TaskAssignedEmp,
                Project TaskProject, String priority, int estimationHours, String CreatorName)
    {
        this.TaskCode = UUID.randomUUID();
        this.TaskTitle = TaskTitle;
        this.Taskdescription = Taskdescription;
        this.StartDate = LocalDateTime.now(); //Now, one a task created. it's created now.
        this.TaskProject = TaskProject;
        this.priority = priority;
        this.TaskAssignedEmp = TaskAssignedEmp;
        this.CreatorName = CreatorName;
        this.taskPhase = "PENDING"; //PENDING BY DEFAULT;
        this.estimationHours = estimationHours;
    }


    //Getters AND setters
    public UUID getTaskCode() {
        return TaskCode;
    }

    public String getTaskdescription() {
        return Taskdescription;
    }

    public String getTaskTitle() {
        return TaskTitle;
    }

    public Employee getTaskAssignedEmp() {
        return TaskAssignedEmp;
    }

    public Project getTaskProject() {
        return TaskProject;
    }

    public String getTaskPhase() {
        return taskPhase;
    }

    public String getPriority() {
        return priority;
    }

    public String getCreatorName() {
        return CreatorName;
    }

    public LocalDateTime getStartDate() {
        return StartDate;
    }

    public LocalDateTime getEndDate() {
        return EndDate;
    }

    public int getEstimationHours() {
        return estimationHours;
    }

    public void setTaskdescription(String taskdescription) {
        Taskdescription = taskdescription;
    }

    public void setTaskTitle(String taskTitle) {
        TaskTitle = taskTitle;
    }

    public void setTaskPhase(String taskPhase) {
        this.taskPhase = taskPhase;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setCreatorName(String creatorName) {
        CreatorName = creatorName;
    }

    public void setStartDate(LocalDateTime startDate) {
        StartDate = startDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        EndDate = endDate;
    }

    public void setEstimationHours(int estimationHours) {
        this.estimationHours = estimationHours;
    }

    public void setTaskAssignedEmp(Employee taskAssignedEmp) {
        TaskAssignedEmp = taskAssignedEmp;
    }
}
