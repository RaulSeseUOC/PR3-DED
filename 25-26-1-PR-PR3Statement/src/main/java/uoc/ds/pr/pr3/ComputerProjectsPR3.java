package uoc.ds.pr.pr3;

import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.pr2.ComputerProjects;

import java.time.LocalDate;

public interface ComputerProjectsPR3 extends ComputerProjects {

    public static final int MAX_NUM_CATEGORIES = 25;
    public static final int MAX_NUM_DEPARTMENTS = 20;


    void addCategory(String categoryId, String name);
    void addOperator(String operatorId, String name, String surname, String address, String categoryId) throws CategoryNotFoundException, CategoryMismatchException, OperatorHasAssignedOrAcceptedTasksException;

    void addDepartment(String departmentId, String name, String coordinatorId) throws CoordinatorNotFoundException;
    void addProject(String projectId, String name, String clientId, String departmentId);

    void addClient(String client, String name, String phone);

    void assignOperatorToDepartment(String operatorId, String departmentId) throws DepartmentNotFoundException, OperatorNotFoundException, OperatorHasAssignedOrAcceptedTasksException;

    Iterator<Operator> getOperatorsByCategory(String categoryId) throws NoOperatorsException;

    Task getNextTask(String coordinatorId, String projectId)
            throws CoordinatorNotFoundException, ProjectNotFoundException, CoordinatorAlreadyHasTaskUnderReviewException,
            ProjectNotAssignedToCoordinatorException, NoTasksException;

    void finishTask(String operatorId, LocalDate actualEnd) throws  OperatorHasNoTaskInProgressException;

    Iterator<Project> getRunningProjectsByClient(String clientId) throws ClientNotFoundException, ClientHasNoRunningProjectsException;

    public void addDependency(String taskId, String dependsOnTaskId)
            throws TaskNotFoundException, TasksBelongToDifferentProjectsException, DependencyAlreadyExistsException, CircularDependencyException;

    public Iterator<Task> getTaskDependencies(String taskId) throws TaskNotFoundException, NoTaskDependenciesException;

    public Iterator<Task> getExecutionOrder(String projectId, String taskId)  throws ProjectNotFoundException, TaskNotFoundException, TasksBelongToDifferentProjectsException;

    public boolean isTaskBlocked(String taskId) throws TaskNotFoundException;

    ComputerProjectsHelperPR3 getComputerProjectsHelperPR3();
}
