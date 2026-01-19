package uoc.ds.pr;

import edu.uoc.ds.traversal.Iterator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import uoc.ds.pr.exceptions.*;
import uoc.ds.pr.model.*;
import uoc.ds.pr.util.DateUtils;

import static uoc.ds.pr.util.CSVUtil.*;

public class ComputerProjectsPR3Test extends ComputerProjectsPR2Test {

    @Before
    public void setUp() throws Exception {
        this.computerProjects = FactoryComputerProjects.getComputerProjects();
        this.helperPR3 = this.computerProjects.getComputerProjectsHelperPR3();
        this.helperPR2 =  this.computerProjects.getComputerProjectsHelper();

    }


    @After
    public void tearDown() {
        this.computerProjects = null;
    }


    @Test
    public void addCategoryTest() {
        Assert.assertEquals(19, helperPR3.numCategories());

        computerProjects.addCategory("MONITORING", "MONITOOOOOORING");
        Assert.assertEquals(19+1, helperPR3.numCategories());

        Category category = helperPR3.getCategory("MONITORING");
        Assert.assertEquals("MONITORING", category.getCategoryId());
        Assert.assertEquals("MONITOOOOOORING", category.getName());

        computerProjects.addCategory("MONITORING", "MONITORING");
        Assert.assertEquals(19+1, helperPR3.numCategories());
        category = helperPR3.getCategory("MONITORING");
        Assert.assertEquals("MONITORING", category.getCategoryId());
        Assert.assertEquals("MONITORING", category.getName());

        computerProjects.addCategory("AUTOMATION", "AUTOMATION");
        Assert.assertEquals(21, helperPR3.numCategories());
    }

    @Test
    public void addClientTest() throws DSException {
        addClients(computerProjects);
        Assert.assertEquals(50, helperPR3.numClients());

        computerProjects.addClient("CLI051", "Dr. Bunsen III", "+1-555-0152");
        Assert.assertEquals(51, helperPR3.numClients());

        computerProjects.addClient("CLI052", "Dr. XXXXXXX III", "+1-XXXX-0153");
        Assert.assertEquals(52, helperPR3.numClients());

        Client c052 = helperPR3.getClient("CLI052");
        Assert.assertEquals("CLI052", c052.getClientId());
        Assert.assertEquals("Dr. XXXXXXX III", c052.getName());
        Assert.assertEquals("+1-XXXX-0153", c052.getPhone());

        computerProjects.addClient("CLI052", "Beaker Jr", "+1-555-0153");
        Assert.assertEquals(52, helperPR3.numClients());
        c052 = helperPR3.getClient("CLI052");
        Assert.assertEquals("CLI052", c052.getClientId());
        Assert.assertEquals("Beaker Jr", c052.getName());
        Assert.assertEquals("+1-555-0153", c052.getPhone());

    }

    @Test
    public void addDepartmentTest() throws DSException {
        addDepartments(computerProjects);
        Assert.assertEquals(5, helperPR3.numDepartments());

        Assert.assertThrows(CoordinatorNotFoundException.class, () -> {
            computerProjects.addDepartment("HR", "HR Departmeeeeent", "XXXXXXXX");
        });


        computerProjects.addDepartment("HR", "HR Departmeeeeent", "COORD1");
        Assert.assertEquals(5+1, helperPR3.numDepartments());

        Department department = helperPR3.getDepartment("HR");
        Assert.assertEquals("HR", department.getDepartmentId());
        Assert.assertEquals("HR Departmeeeeent", department.getName());
        Assert.assertEquals("COORD1", department.getCoordinator().getId());


        computerProjects.addDepartment("HR", "HR Department", "COORD1");
        Assert.assertEquals(6, helperPR3.numDepartments());
        Assert.assertEquals("HR", department.getDepartmentId());
        Assert.assertEquals("HR Department", department.getName());
        Assert.assertEquals("COORD1", department.getCoordinator().getId());

        Coordinator coord1 = helperPR2.getCoordinator("COORD1");
        Assert.assertEquals("HR", coord1.getDepartament().getDepartmentId());

        computerProjects.addDepartment("HR", "HR Department", "COORD2");
        Assert.assertEquals(6, helperPR3.numDepartments());
        Assert.assertEquals("HR", department.getDepartmentId());
        Assert.assertEquals("HR Department", department.getName());
        Assert.assertEquals("COORD2", department.getCoordinator().getId());

        Coordinator coord2 = helperPR2.getCoordinator("COORD2");
        Assert.assertEquals("HR", coord2.getDepartament().getDepartmentId());

        Department qa = helperPR3.getDepartment("QA");
        Assert.assertEquals("QA", qa.getDepartmentId());
        Assert.assertEquals("COORD5", qa.getCoordinator().getId());
    }



    @Test
    public void assignOperatorToDepartmentTest() throws DSException {
        addDepartmentTest();
        addOperatorTest();

        Assert.assertThrows(OperatorNotFoundException.class, () -> {
            computerProjects.assignOperatorToDepartment("XXXX","QA");
        });

        Assert.assertThrows(DepartmentNotFoundException.class, () -> {
            computerProjects.assignOperatorToDepartment("OP27","XXXX");
        });

        assignOperator2Departments(computerProjects);

        Assert.assertEquals(6, helperPR3.numDepartments());
        Assert.assertEquals(30, helperPR2.numOperators());

        Assert.assertEquals(6, helperPR3.numOperatorsByDepartment("WEB"));
        Assert.assertEquals(7, helperPR3.numOperatorsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(5, helperPR3.numOperatorsByDepartment("MOBILE_APP"));
        Assert.assertEquals(4, helperPR3.numOperatorsByDepartment("HELP_DESK"));
        Assert.assertEquals(6, helperPR3.numOperatorsByDepartment("QA"));

        Operator op23 = helperPR2.getOperator("OP23");
        Assert.assertEquals("CYBER_SECURITY", op23.getDepartment().getDepartmentId());

        computerProjects.assignOperatorToDepartment("OP23","QA");
        Assert.assertEquals(6, helperPR3.numOperatorsByDepartment("WEB"));
        Assert.assertEquals(6, helperPR3.numOperatorsByDepartment("CYBER_SECURITY"));
        Assert.assertEquals(5, helperPR3.numOperatorsByDepartment("MOBILE_APP"));
        Assert.assertEquals(4, helperPR3.numOperatorsByDepartment("HELP_DESK"));
        Assert.assertEquals(7, helperPR3.numOperatorsByDepartment("QA"));

         op23 = helperPR2.getOperator("OP23");
        Assert.assertEquals("QA", op23.getDepartment().getDepartmentId());

    }

    @Test
    public void getOperatorsByCategoryTest() throws DSException {

        addOperatorTest();

        Assert.assertThrows(NoOperatorsException.class, () -> {
            computerProjects.getOperatorsByCategory("DOCUMENTATION");
        });

        Assert.assertEquals(7, helperPR3.numOperatorsByCategory("SECURITY"));
        Iterator<Operator> it = computerProjects.getOperatorsByCategory("SECURITY");

        Assert.assertTrue(it.hasNext());
        Operator op10 = it.next();
        Assert.assertEquals("OP10", op10.getId());

        Assert.assertTrue(it.hasNext());
        Operator op13 = it.next();
        Assert.assertEquals("OP13", op13.getId());


        Assert.assertTrue(it.hasNext());
        Operator op16 = it.next();
        Assert.assertEquals("OP16", op16.getId());

        Assert.assertTrue(it.hasNext());
        Operator op23 = it.next();
        Assert.assertEquals("OP23", op23.getId());

        Assert.assertTrue(it.hasNext());
        Operator op24= it.next();
        Assert.assertEquals("OP24", op24.getId());

        Assert.assertTrue(it.hasNext());
        Operator op3= it.next();
        Assert.assertEquals("OP3", op3.getId());

        Assert.assertTrue(it.hasNext());
        Operator op9= it.next();
        Assert.assertEquals("OP9", op9.getId());

        Assert.assertFalse(it.hasNext());
    }



    @Test
    public void getNextTaskTest()  throws DSException {
        addCoordinators(computerProjects);
        addCategories(computerProjects);
        addDepartments(computerProjects);
        addClients(computerProjects);
        addProjects(computerProjects);
        addTasks(computerProjects);

        Assert.assertThrows(CoordinatorNotFoundException.class, () -> {
            computerProjects.getNextTask("COORDXXX", "PROJ001");
        });


        Assert.assertThrows(ProjectNotFoundException.class, () -> {
            computerProjects.getNextTask("COORD2", "PROJXXXXXX");
        });

        Assert.assertThrows(ProjectNotAssignedToCoordinatorException.class, () -> {
            computerProjects.getNextTask("COORD2", "PROJ001");
        });

        Task nextTask = computerProjects.getNextTask("COORD5", "PROJ001");

        Assert.assertEquals("TASK014", nextTask.getTaskId());
        Assert.assertEquals(TaskStatus.IN_REVIEW, nextTask.getStatus());
        Assert.assertEquals(UrgencyLevel.CRITICAL, nextTask.getUrgencyLevel());
        Assert.assertEquals(DateUtils.createLocalDate("23-12-2025"), nextTask.getPlannedStart());
        Assert.assertEquals(DateUtils.createLocalDate("04-01-2026"), nextTask.getPlannedEnd());

        Assert.assertThrows(CoordinatorAlreadyHasTaskUnderReviewException.class, () -> {
            computerProjects.getNextTask("COORD5", "PROJ001");
        });

        Assert.assertThrows(NoTasksException.class, () -> {
            computerProjects.getNextTask("COORD2", "PROJ007");
        });
    }


    @Test
    public void finishTaskTest()  throws DSException {
        doTaskByOperatorTest();

        Assert.assertThrows(OperatorHasNoTaskInProgressException.class, () -> {
            computerProjects.finishTask("OP30", DateUtils.createLocalDate("27-12-2025"));
        });


        computerProjects.finishTask("OP5", DateUtils.createLocalDate("27-12-2025"));

        computerProjects.finishTask("OP26", DateUtils.createLocalDate("27-12-2025"));


        Assert.assertEquals(1, helperPR2.numCompletedTasksByOperator("OP5"));
        Assert.assertEquals(1, helperPR2.numCompletedTasksByOperator("OP26"));

        Task task2 = helperPR2.getTask("TASK002");
        Task task14 = helperPR2.getTask("TASK014");

        Assert.assertEquals(TaskStatus.COMPLETED, task2.getStatus());
        Assert.assertEquals(TaskStatus.COMPLETED, task14.getStatus());
    }


    @Test
    public void getRunningProjectsByClientTest() throws DSException {

        doTaskByOperatorTest();

        Assert.assertThrows(ClientNotFoundException.class, () -> {
            computerProjects.getRunningProjectsByClient("CLIXXX");
        });

        Assert.assertThrows(ClientHasNoRunningProjectsException.class, () -> {
            computerProjects.getRunningProjectsByClient("CLI043");
        });


        Iterator<Project> it = computerProjects.getRunningProjectsByClient("CLI002");

        Assert.assertTrue(it.hasNext());
        Project project = it.next();
        Assert.assertEquals("PROJ001", project.getId());

        Assert.assertTrue(it.hasNext());
        project = it.next();
        Assert.assertEquals("PROJ003", project.getId());

        Assert.assertTrue(it.hasNext());
        project = it.next();
        Assert.assertEquals("PROJ005", project.getId());

        Assert.assertTrue(it.hasNext());
        project = it.next();
        Assert.assertEquals("PROJ007", project.getId());

        Assert.assertTrue(it.hasNext());
        project = it.next();
        Assert.assertEquals("PROJ008", project.getId());

        Assert.assertTrue(it.hasNext());
        project = it.next();
        Assert.assertEquals("PROJ009", project.getId());

        Assert.assertFalse(it.hasNext());
    }


}