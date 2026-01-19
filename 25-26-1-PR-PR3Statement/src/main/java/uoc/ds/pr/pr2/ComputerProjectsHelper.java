package uoc.ds.pr.pr2;

public interface ComputerProjectsHelper {
    Operator getOperator(String id);
    int numOperators();

    Coordinator getCoordinator(String id);
    int numCoordinators();

    Project getProject(String id);
    int numProjects();

    int numProjectsByCoordinator(String coordId);

    int numUnassignedTasks();
    int numUnassignedTasksByProject(String projectId);

    Task getTask(String taskId);

    int numAssignedTasksByOperator(String operatorId);

    int numAcceptedTasksByOperator(String operatorId);

    int numCompletedTasksByOperator(String operatorId);

    int numRejectedTasksByOperator(String operatorId);

    int numRejectingOperatorsByTask(String taskId);

    int numTasks();
}
