package uoc.ds.pr.pr2;


import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.UrgencyLevel;

import java.time.LocalDate;

public interface ComputerProjects {
    static final int MAX_NUM_OPERATORS = 40;
    static final int MAX_NUM_COORDINATORS = 35;

    @Deprecated
    Operator addOperator(String operatorId, String name, String surname, String address);

    void addCoordinator(String coordinatorId, String name, String surname, String address);


    @Deprecated
    void addProject(String projectId, String name, String coordinatorId);

    void registerTaskInProject(String taskId, String projectId, String categoryId, UrgencyLevel urgencyLevel, LocalDate plannedStart, LocalDate plannedEnd, String description)
            throws ProjectNotFoundException, InvalidDateRangeException;

    Task assignTaskToOperator(String operatorId, String coordinatorId)
            throws OperatorNotFoundException, CoordinatorNotFoundException, CoordinatorHasNoTasksUnderReviewException,
            TaskOperatorCategoryMismatchException, OperatorDepartmentMismatchException;

    void acceptTaskByOperator(String operatorId, String taskId) throws OperatorNotFoundException, TaskNotAssignedToOperatorException;

    void doTaskByOperator(String operatorId, LocalDate actualStart) throws OperatorNotFoundException, NoAcceptedTasksException;

    void rejectTaskByOperator(String operatorId, String taskId) throws OperatorNotFoundException, TaskNotAssignedToOperatorException, NoAssignedTasksException ;

    Iterator<Task> getAssignedTasksToOperator(String operatorId) throws OperatorNotFoundException, NoAssignedTasksException;

    Iterator<Task> getAllDoneTasksByOperator(String operatorId) throws OperatorNotFoundException, NoCompletedTasksException;

    Iterator<Task> getRejectedTasksByOperator(String operatorId) throws OperatorNotFoundException, NoRejectedTasksException;

    Operator getOperatorWorksTheMost() throws OperatorNotFoundException;

    Operator getOperatorRejectsTheMost() throws OperatorNotFoundException;

    ComputerProjectsHelper getComputerProjectsHelper();

}


