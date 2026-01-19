package uoc.ds.pr;

import edu.uoc.ds.traversal.Iterator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import uoc.ds.pr.exceptions.*;
import uoc.ds.pr.model.*;
import uoc.ds.pr.pr2.ComputerProjectsHelper;
import uoc.ds.pr.pr3.ComputerProjectsHelperPR3;
import uoc.ds.pr.pr3.ComputerProjectsPR3;

import static uoc.ds.pr.util.CSVUtil.*;

public class ComputerProjectsPR3PlusTest  {
    private ComputerProjectsPR3 computerProjects;
    private ComputerProjectsHelperPR3 helperPR3;
    private ComputerProjectsHelper helperPR2;

    @Before
    public void setUp() throws Exception {
        this.computerProjects = new ComputerProjectsPR3Impl();
        this.helperPR2 = computerProjects.getComputerProjectsHelper();
        this.helperPR3 = computerProjects.getComputerProjectsHelperPR3();
    }


    @After
    public void tearDown() {
        this.computerProjects = null;
        this.helperPR3 = null;
        this.helperPR2 = null;
    }


    @Test
    public void addDependencyTest() throws DSException {

        addCategories(computerProjects);
        addClients(computerProjects);
        addCoordinators(computerProjects);
        addOperators(computerProjects);
        addDepartments(computerProjects);
        addProjects(computerProjects);
        addTasksPlus(computerProjects);

        Assert.assertEquals(5, helperPR2.numTasks());


        Assert.assertThrows(TaskNotFoundException.class, () -> {
            computerProjects.addDependency("XXXXXX", "TASK004");
        });


        Assert.assertThrows(TaskNotFoundException.class, () -> {
            computerProjects.addDependency("TASK001", "XXXXXXX");
        });

        computerProjects.addDependency("TASK002", "TASK001");
        computerProjects.addDependency("TASK003", "TASK002");
        computerProjects.addDependency("TASK004", "TASK003");
    }


    @Test
    public void getTaskDependencies() throws DSException {
        addDependencyTest();


        Iterator<Task> it = computerProjects.getTaskDependencies("TASK002");
        Assert.assertEquals("TASK001", it.next().getTaskId());
        Assert.assertFalse(it.hasNext());

        it = computerProjects.getTaskDependencies("TASK003");
        Assert.assertEquals("TASK002", it.next().getTaskId());
        Assert.assertFalse(it.hasNext());

        it = computerProjects.getTaskDependencies("TASK004");
        Assert.assertEquals("TASK003", it.next().getTaskId());
        Assert.assertFalse(it.hasNext());


        Assert.assertThrows(NoTaskDependenciesException.class, () -> {
            computerProjects.getTaskDependencies("TASK001");
        });

    }

    @Test
    public void getExecutionOrderTest() throws DSException {
        addDependencyTest();

        Iterator<Task> it = computerProjects.getExecutionOrder("PROJ001","TASK001");
        Assert.assertTrue(it.hasNext());
        Assert.assertEquals("TASK002", it.next().getTaskId());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals("TASK003", it.next().getTaskId());

        Assert.assertTrue(it.hasNext());
        Assert.assertEquals("TASK004", it.next().getTaskId());


        it = computerProjects.getExecutionOrder("PROJ001", "TASK003");
        Assert.assertTrue(it.hasNext());
        Assert.assertEquals("TASK004", it.next().getTaskId());
    }


    @Test
    public void isTaskBlockedTest() throws DSException {
        addDependencyTest();

        Task task1 = helperPR2.getTask("TASK001");
        Task task2 = helperPR2.getTask("TASK002");
        Task task3 = helperPR2.getTask("TASK003");
        Task task4 = helperPR2.getTask("TASK004");

        Assert.assertThrows(TaskNotFoundException.class, () -> {
            computerProjects.isTaskBlocked("XXXXXXX");
        });


        Assert.assertTrue(computerProjects.isTaskBlocked("TASK002"));

        task1.setStatus(TaskStatus.COMPLETED);


    }

}