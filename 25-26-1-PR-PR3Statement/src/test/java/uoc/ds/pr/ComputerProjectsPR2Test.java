package uoc.ds.pr;

import edu.uoc.ds.traversal.Iterator;
import org.junit.Assert;
import org.junit.Test;
import uoc.ds.pr.pr2.ComputerProjectsHelper;
import uoc.ds.pr.exceptions.*;
import uoc.ds.pr.pr3.ComputerProjectsHelperPR3;
import uoc.ds.pr.pr3.ComputerProjectsPR3;
import uoc.ds.pr.util.DateUtils;

import static uoc.ds.pr.util.CSVUtil.*;

public abstract class ComputerProjectsPR2Test {


    protected ComputerProjectsPR3 computerProjects;
    protected ComputerProjectsHelper helperPR2;
    protected ComputerProjectsHelperPR3 helperPR3;


    public abstract void addClientTest() throws DSException;
    public abstract void addDepartmentTest() throws DSException;
    public abstract void getNextTaskTest() throws DSException;
    public abstract void finishTaskTest() throws DSException;

    @Test
    public void addOperatorTest() throws DSException {
        Assert.assertEquals(28, helperPR2.numOperators());
        Assert.assertEquals(7, helperPR3.numOperatorsByCategory("SECURITY"));
        Assert.assertEquals(4, helperPR3.numOperatorsByCategory("SUPPORT"));
        Assert.assertEquals(5, helperPR3.numOperatorsByCategory("QUALITY_ASSURANCE"));
        Assert.assertEquals(5, helperPR3.numOperatorsByCategory("DATABASE"));
        Assert.assertEquals(5, helperPR3.numOperatorsByCategory("PERFORMANCE"));

        Assert.assertThrows(CategoryNotFoundException.class, () -> {
            computerProjects.addOperator("OP35", "Operator 35", "SURNAME 35", "Address 35", "XXXXXXXX");
        });


        computerProjects.addOperator("OP35", "Operator 35", "SURNAME 35", "Address 35", "ARCHITECTURE");
        Assert.assertEquals(28 + 1, helperPR2.numOperators());

        Assert.assertEquals(1, helperPR3.numOperatorsByCategory("ARCHITECTURE"));

        computerProjects.addOperator("OP36", "Operator 366", "SURNAME 366", "Address 366", "ARCHITECTURE");
        Assert.assertEquals(29 + 1, helperPR2.numOperators());

        Operator op = helperPR2.getOperator("OP36");
        Assert.assertEquals("Operator 366", op.getName());
        Assert.assertEquals("SURNAME 366", op.getSurname());
        Assert.assertEquals("Address 366", op.getAddress());
        Assert.assertEquals("ARCHITECTURE", op.getCategoryName());

        computerProjects.addOperator("OP36", "Operator 36", "SURNAME 36", "Address 36", "ARCHITECTURE");
        Assert.assertEquals(30, helperPR2.numOperators());

        op = helperPR2.getOperator("OP36");
        Assert.assertEquals("Operator 36", op.getName());
        Assert.assertEquals("SURNAME 36", op.getSurname());
        Assert.assertEquals("Address 36", op.getAddress());
        Assert.assertEquals("ARCHITECTURE", op.getCategoryName());

        Assert.assertEquals(2, helperPR3.numOperatorsByCategory("ARCHITECTURE"));
        Assert.assertEquals(0, helperPR3.numOperatorsByCategory("MAINTENANCE"));

        Assert.assertThrows(CategoryMismatchException.class, () -> {
            computerProjects.addOperator("OP36", "Operator 36", "SURNAME 36", "Address 36", "MAINTENANCE");
        });


        Assert.assertEquals(2, helperPR3.numOperatorsByCategory("ARCHITECTURE"));
        Assert.assertEquals(0, helperPR3.numOperatorsByCategory("MAINTENANCE"));
    }


    @Test
    public void addCoordinatorTest() {
        Assert.assertEquals(5, helperPR2.numCoordinators());
        computerProjects.addCoordinator("COORD35", "Coordinator 35", "SURNAME 35", "Address 35");
        Assert.assertEquals(5 + 1, helperPR2.numCoordinators());

        computerProjects.addCoordinator("COORD36", "Coordinator 366", "SURNAME 366", "Address 366");
        Assert.assertEquals(6 + 1, helperPR2.numCoordinators());

        Coordinator coordinator = helperPR2.getCoordinator("COORD36");
        Assert.assertEquals("Coordinator 366", coordinator.getName());
        Assert.assertEquals("SURNAME 366", coordinator.getSurname());
        Assert.assertEquals("Address 366", coordinator.getAddress());

        computerProjects.addCoordinator("COORD36", "Coordinator 36", "SURNAME 36", "Address 36");
        Assert.assertEquals(7, helperPR2.numCoordinators());

        coordinator = helperPR2.getCoordinator("COORD36");
        Assert.assertEquals("Coordinator 36", coordinator.getName());
        Assert.assertEquals("SURNAME 36", coordinator.getSurname());
        Assert.assertEquals("Address 36", coordinator.getAddress());

    }


    @Test
    public void addProjectTest() throws DSException {
        Assert.assertEquals(5, helperPR2.numCoordinators());
        Assert.assertEquals(28, helperPR2.numOperators());
        Assert.assertEquals(0, helperPR2.numProjects());

        addClientTest();
        addDepartmentTest();
        addProjects(computerProjects);

        Assert.assertEquals(7, helperPR2.numProjects());
        Assert.assertEquals(28, helperPR2.numOperators());
        Assert.assertEquals(5, helperPR2.numCoordinators());
        Assert.assertEquals(52, helperPR3.numClients());


        Assert.assertEquals(4, helperPR3.numProjectsByClient("CLI002"));
        Assert.assertEquals(3, helperPR3.numProjectsByClient("CLI004"));

        Assert.assertEquals(2, helperPR3.numProjectsByDepartment("WEB"));
        Assert.assertEquals(2, helperPR3.numProjectsByDepartment("MOBILE_APP"));
        Assert.assertEquals(2, helperPR3.numProjectsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(1, helperPR3.numProjectsByDepartment("QA"));




        computerProjects.addProject("PROJ008", "Stealth Drone Control", "CLI002", "MOBILE_APP");
        computerProjects.addProject("PROJ009", "Utility Belt Inventory App", "CLI002", "WEB");
        computerProjects.addProject("PROJ010", "Utility VVVVVV Monitoring", "CLI002", "MOBILE_APP");

        Assert.assertEquals(10, helperPR2.numProjects());
        Assert.assertEquals(7, helperPR3.numProjectsByClient("CLI002"));
        Assert.assertEquals(3, helperPR3.numProjectsByClient("CLI004"));

        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("WEB"));
        Assert.assertEquals(4, helperPR3.numProjectsByDepartment("MOBILE_APP"));
        Assert.assertEquals(2, helperPR3.numProjectsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(1, helperPR3.numProjectsByDepartment("QA"));


        Assert.assertEquals(10, helperPR2.numProjects());

        computerProjects.addProject("PROJ010", "Utility Vision Monitoring", "CLI002","MOBILE_APP");
        Assert.assertEquals(10, helperPR2.numProjects());
        Project project = helperPR2.getProject("PROJ010");
        Assert.assertEquals("Utility Vision Monitoring", project.getName());

        Assert.assertEquals(7, helperPR3.numProjectsByClient("CLI002"));
        Assert.assertEquals(3, helperPR3.numProjectsByClient("CLI004"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("WEB"));
        Assert.assertEquals(4, helperPR3.numProjectsByDepartment("MOBILE_APP"));
        Assert.assertEquals(2, helperPR3.numProjectsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(1, helperPR3.numProjectsByDepartment("QA"));


        computerProjects.addProject("PROJ010", "Utility Vision Monitoring", "CLI002","CYBER_SECURITY");
        Assert.assertEquals(10, helperPR2.numProjects());
        Assert.assertEquals(7, helperPR3.numProjectsByClient("CLI002"));
        Assert.assertEquals(3, helperPR3.numProjectsByClient("CLI004"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("WEB"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("MOBILE_APP"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(1, helperPR3.numProjectsByDepartment("QA"));

        computerProjects.addProject("PROJ010", "Utility Vision Monitoring", "CLI004","CYBER_SECURITY");
        Assert.assertEquals(10, helperPR2.numProjects());
        Assert.assertEquals(6, helperPR3.numProjectsByClient("CLI002"));
        Assert.assertEquals(4, helperPR3.numProjectsByClient("CLI004"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("WEB"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("MOBILE_APP"));
        Assert.assertEquals(3, helperPR3.numProjectsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(1, helperPR3.numProjectsByDepartment("QA"));

        }

    @Test
    public void registerTaskInProjectTest() throws DSException {

        Assert.assertEquals(0, helperPR2.numUnassignedTasks());
        Assert.assertEquals(0, helperPR2.numProjects());
        addProjectTest();
        addTasks(computerProjects);
        Assert.assertEquals(10, helperPR2.numProjects());
        Assert.assertEquals(30, helperPR2.numUnassignedTasks());
        Assert.assertEquals(18, helperPR2.numUnassignedTasksByProject("PROJ001"));
        Assert.assertEquals(4, helperPR2.numUnassignedTasksByProject("PROJ002"));
        Assert.assertEquals(3, helperPR2.numUnassignedTasksByProject("PROJ003"));
        Assert.assertEquals(5, helperPR2.numUnassignedTasksByProject("PROJ004"));

        Assert.assertThrows(ProjectNotFoundException.class, () -> {
            computerProjects.registerTaskInProject("TASK5000", "PROJXXXX", "QUALITY_ASSURANCE",
                    UrgencyLevel.LOW,DateUtils.createLocalDate("18-12-2025"), DateUtils.createLocalDate("21-12-2025"), "Description1");
        });

        Assert.assertThrows(InvalidDateRangeException.class, () -> {
            computerProjects.registerTaskInProject("TASK5000", "PROJ001", "INFRASTRUCTURE",
                    UrgencyLevel.LOW,DateUtils.createLocalDate("25-12-2025"), DateUtils.createLocalDate("21-12-2025"), "Description1");
        });

        computerProjects.registerTaskInProject("TASK5000", "PROJ001", "QUALITY_ASSURANCE",
                UrgencyLevel.LOW,DateUtils.createLocalDate("21-12-2025"), DateUtils.createLocalDate("25-12-2025"),
                "Add multilingual support for AI assistant");

        Assert.assertEquals(30 + 1, helperPR2.numUnassignedTasks());
        Assert.assertEquals(18 + 1, helperPR2.numUnassignedTasksByProject("PROJ001"));
        Assert.assertEquals(4, helperPR2.numUnassignedTasksByProject("PROJ002"));
        Assert.assertEquals(3, helperPR2.numUnassignedTasksByProject("PROJ003"));
        Assert.assertEquals(5, helperPR2.numUnassignedTasksByProject("PROJ004"));

        Task task = helperPR2.getTask("TASK5000");
        Assert.assertEquals(TaskStatus.REGISTERED, task.getStatus());
    }


    @Test
    public void assignTaskToOperatorTest() throws DSException {
        registerTaskInProjectTest();


        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.assignTaskToOperator("OPXXXXXX", "TASK5000");
        });

        Assert.assertThrows(CoordinatorNotFoundException.class, () -> {
            computerProjects.assignTaskToOperator("OP15", "COORDXXXXX");
        });

        assignOperator2Departments(computerProjects);
        Task nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK014", nextTask.getTaskId());

        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP15"));
        Operator operator15 = helperPR2.getOperator("OP15");
        Operator operator30 = helperPR2.getOperator("OP30");

        Task task14 = helperPR2.getTask("TASK014");

        Assert.assertEquals("QUALITY_ASSURANCE", operator15.getCategory().getCategoryId());
        Assert.assertEquals("INFRASTRUCTURE", task14.getCategory().getCategoryId());

        Assert.assertThrows(TaskOperatorCategoryMismatchException.class, () -> {
            computerProjects.assignTaskToOperator("OP15", "COORD5");
        });

        Assert.assertEquals("QA", operator15.getDepartment().getDepartmentId());
        Assert.assertEquals("MOBILE_APP", operator30.getDepartment().getDepartmentId());

        Assert.assertEquals("QA", task14.getProject().getDepartment().getDepartmentId());

        Assert.assertThrows(OperatorDepartmentMismatchException.class, () -> {
            computerProjects.assignTaskToOperator("OP30", "COORD5");
        });

        nextTask = computerProjects.assignTaskToOperator("OP26", "COORD5");

        Assert.assertEquals(0 + 1, helperPR2.numAssignedTasksByOperator("OP26"));
        Assert.assertEquals("TASK014", nextTask.getTaskId());
        Assert.assertEquals("TASK014", task14.getTaskId());
        Assert.assertEquals(TaskStatus.ASSIGNED, task14.getStatus());


        Assert.assertThrows(CoordinatorHasNoTasksUnderReviewException.class, () -> {
            computerProjects.assignTaskToOperator("OP17", "COORD5");
        });


        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK002", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        Task task02 = helperPR2.getTask("TASK002");
        Assert.assertEquals("QUALITY_ASSURANCE", task02.getCategory().getCategoryId());
        Operator op05 = helperPR2.getOperator("OP5");
        Assert.assertEquals("QUALITY_ASSURANCE", op05.getCategory().getCategoryId());

        nextTask = computerProjects.assignTaskToOperator("OP5", "COORD5");
        Assert.assertEquals("TASK002", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.ASSIGNED, nextTask.getStatus());

        Assert.assertEquals(1, helperPR2.numAssignedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP15"));
        Assert.assertEquals(1, helperPR2.numAssignedTasksByOperator("OP26"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP30"));


        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK001", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        nextTask = computerProjects.assignTaskToOperator("OP5", "COORD5");

        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK003", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        nextTask = computerProjects.assignTaskToOperator("OP5", "COORD5");

        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK5000", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        nextTask = computerProjects.assignTaskToOperator("OP20", "COORD5");

        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK027", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        nextTask = computerProjects.assignTaskToOperator("OP20", "COORD5");

        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK022", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        nextTask = computerProjects.assignTaskToOperator("OP20", "COORD5");

        nextTask = computerProjects.getNextTask("COORD5", "PROJ001");
        Assert.assertEquals("TASK030", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());

        nextTask = computerProjects.assignTaskToOperator("OP20", "COORD5");

    }


    @Test
    public void acceptTaskByOperatorTest() throws DSException {
        assignTaskToOperatorTest();

        Assert.assertEquals(3, helperPR2.numAssignedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP15"));
        Assert.assertEquals(4, helperPR2.numAssignedTasksByOperator("OP20"));
        Assert.assertEquals(1, helperPR2.numAssignedTasksByOperator("OP26"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP30"));
        Assert.assertEquals(3, helperPR2.numAssignedTasksByOperator("OP5"));

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.acceptTaskByOperator("OPXXX", "TASK5000");
        });

        Assert.assertThrows(TaskNotAssignedToOperatorException.class, () -> {
            computerProjects.acceptTaskByOperator("OP15", "TASK002");
        });

        computerProjects.acceptTaskByOperator("OP5", "TASK002");
        computerProjects.acceptTaskByOperator("OP26", "TASK014");

        Assert.assertEquals(2, helperPR2.numAssignedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP15"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP26"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP30"));

        Task task2 = helperPR2.getTask("TASK002");
        Assert.assertEquals(TaskStatus.ACCEPTED, task2.getStatus());
        Assert.assertEquals("OP5", task2.getOperator().getId());

        Task task14 = helperPR2.getTask("TASK014");
        Assert.assertEquals(TaskStatus.ACCEPTED, task14.getStatus());
        Assert.assertEquals("OP26", task14.getOperator().getId());


        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP26"));

    }


    @Test
    public void doTaskByOperatorTest() throws DSException {

        acceptTaskByOperatorTest();

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.doTaskByOperator("OPXXXX", DateUtils.createLocalDate("20-12-2025"));
        });

        Assert.assertThrows(NoAcceptedTasksException.class, () -> {
            computerProjects.doTaskByOperator("OP3", DateUtils.createLocalDate("20-12-2025"));
        });

        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP26"));

        computerProjects.doTaskByOperator("OP5", DateUtils.createLocalDate("20-12-2025"));
        computerProjects.doTaskByOperator("OP26", DateUtils.createLocalDate("21-12-2025"));

        Assert.assertEquals(0, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAcceptedTasksByOperator("OP26"));


        Operator op5 = helperPR2.getOperator("OP5");
        Operator op26 = helperPR2.getOperator("OP26");

        Task  task2 = helperPR2.getTask("TASK002");
        Task  task14 = helperPR2.getTask("TASK014");

        Assert.assertEquals("TASK002", op5.getInProgressTask().getTaskId());
        Assert.assertEquals("TASK014", op26.getInProgressTask().getTaskId());
        Assert.assertEquals(TaskStatus.IN_PROGRESS, task2.getStatus());
        Assert.assertEquals(TaskStatus.IN_PROGRESS, task14.getStatus());

        
        Assert.assertThrows(NoAcceptedTasksException.class, () -> {
            computerProjects.doTaskByOperator("OP16", DateUtils.createLocalDate("20-12-2025"));
        });




        Assert.assertEquals(0, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAcceptedTasksByOperator("OP26"));

        Assert.assertEquals(0, helperPR2.numCompletedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numCompletedTasksByOperator("OP26"));
    }

    @Test
    public void rejectTaskByOperatorTest() throws DSException {
        acceptTaskByOperatorTest();

        Assert.assertEquals(2, helperPR2.numAssignedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP15"));
        Assert.assertEquals(4, helperPR2.numAssignedTasksByOperator("OP20"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP26"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP30"));

        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP26"));

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.rejectTaskByOperator("OPXXXX", "TASK005");
        });

        Assert.assertThrows(NoAssignedTasksException.class, () -> {
            computerProjects.rejectTaskByOperator("OP3", "TASK005");
        });

        Assert.assertThrows(TaskNotAssignedToOperatorException.class, () -> {
            computerProjects.rejectTaskByOperator("OP5", "TASK008");
        });


        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP26"));

        computerProjects.rejectTaskByOperator("OP5", "TASK001");

        Assert.assertEquals(1, helperPR2.numAssignedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numAssignedTasksByOperator("OP26"));

        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP5"));
        Assert.assertEquals(1, helperPR2.numAcceptedTasksByOperator("OP26"));

        Assert.assertEquals(1, helperPR2.numRejectedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numRejectedTasksByOperator("OP26"));

        Assert.assertEquals(1, helperPR2.numRejectingOperatorsByTask("TASK001"));

        Task task2 = helperPR2.getTask("TASK001");
        Assert.assertEquals(TaskStatus.REJECTED, task2.getStatus());
    }

    @Test
    public void getAssignedTasksToOperatorTest() throws DSException {

        assignTaskToOperatorTest();

        Assert.assertThrows(NoAssignedTasksException.class, () -> {
            computerProjects.getAssignedTasksToOperator("OP4");
        });

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.getAssignedTasksToOperator("OPZZZZ");
        });

        Iterator<Task> it = computerProjects.getAssignedTasksToOperator("OP20");

        Assert.assertTrue(it.hasNext());
        Task task5000 = it.next();
        Assert.assertEquals("TASK5000", task5000.getTaskId());

        Assert.assertTrue(it.hasNext());
        Task task1 = it.next();
        Assert.assertEquals("TASK027", task1.getTaskId());

        Assert.assertTrue(it.hasNext());
        Task task3 = it.next();
        Assert.assertEquals("TASK022", task3.getTaskId());

        Assert.assertTrue(it.hasNext());
        Task task5 = it.next();
        Assert.assertEquals("TASK030", task5.getTaskId());

        Assert.assertFalse(it.hasNext());
    }

    @Test
    public void getAllDoneTakssByOperatorTest() throws DSException {
        finishTaskTest();

        Assert.assertThrows(NoCompletedTasksException.class, () -> {
            computerProjects.getAllDoneTasksByOperator("OP4");
        });

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.getAllDoneTasksByOperator("OPZZZZ");
        });

        Iterator<Task> it = computerProjects.getAllDoneTasksByOperator("OP5");

        Assert.assertTrue(it.hasNext());
        Task task1 = it.next();
        Assert.assertEquals("TASK002", task1.getTaskId());

        Assert.assertFalse(it.hasNext());
    }

    @Test
    public void getAllRejectedTasksByOperatorTest() throws DSException {
        rejectTaskByOperatorTest();

        Assert.assertThrows(NoRejectedTasksException.class, () -> {
            computerProjects.getRejectedTasksByOperator("OP4");
        });

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.getRejectedTasksByOperator("OPZZZZ");
        });

        Iterator<Task> it = computerProjects.getRejectedTasksByOperator("OP5");

        Assert.assertTrue(it.hasNext());
        Task task1 = it.next();
        Assert.assertEquals("TASK001", task1.getTaskId());

        Assert.assertFalse(it.hasNext());
    }

    @Test
    public void getOperatorWorksTheMostTest() throws DSException {

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.getOperatorWorksTheMost();
        });

        finishTaskTest();

        Operator operator = computerProjects.getOperatorWorksTheMost();
        Assert.assertEquals("OP5", operator.getId());

        Assert.assertEquals(0, helperPR2.numCompletedTasksByOperator("OP15"));
        Assert.assertEquals(1, helperPR2.numCompletedTasksByOperator("OP5"));

        computerProjects.acceptTaskByOperator("OP20", "TASK027");
        computerProjects.acceptTaskByOperator("OP20", "TASK022");
        computerProjects.doTaskByOperator("OP20", DateUtils.createLocalDate("20-12-2025"));
        computerProjects.doTaskByOperator("OP20", DateUtils.createLocalDate("20-12-2025"));
        Assert.assertEquals(0, helperPR2.numCompletedTasksByOperator("OP15"));
        Assert.assertEquals(1, helperPR2.numCompletedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numCompletedTasksByOperator("OP20"));

        operator = computerProjects.getOperatorWorksTheMost();
        Assert.assertEquals("OP5", operator.getId());

        Assert.assertEquals(1, helperPR2.numCompletedTasksByOperator("OP5"));
        Assert.assertEquals(0, helperPR2.numCompletedTasksByOperator("OP20"));

    }

    @Test
    public void getOperatorRejectsTheMostTest() throws DSException {
        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.getOperatorRejectsTheMost();
        });

        rejectTaskByOperatorTest();

        Operator operator = computerProjects.getOperatorRejectsTheMost();

        Assert.assertEquals("OP5", operator.getId());
        Assert.assertEquals(0, helperPR2.numRejectedTasksByOperator("OP15"));
        Assert.assertEquals(1, helperPR2.numRejectedTasksByOperator("OP5"));

        computerProjects.rejectTaskByOperator("OP20", "TASK030");
        computerProjects.rejectTaskByOperator("OP20", "TASK022");
        computerProjects.rejectTaskByOperator("OP20", "TASK027");

        Assert.assertEquals(0, helperPR2.numRejectedTasksByOperator("OP15"));
        Assert.assertEquals(1, helperPR2.numRejectedTasksByOperator("OP5"));
        Assert.assertEquals(3, helperPR2.numRejectedTasksByOperator("OP20"));

        operator = computerProjects.getOperatorRejectsTheMost();
        Assert.assertEquals("OP20", operator.getId());
    }

}