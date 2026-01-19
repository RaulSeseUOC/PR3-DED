package uoc.ds.pr.util;

import org.apache.commons.csv.CSVParser;

import java.io.IOException;
import org.apache.commons.csv.*;
import uoc.ds.pr.pr3.ComputerProjectsPR3;
import uoc.ds.pr.UrgencyLevel;
import uoc.ds.pr.pr2.ComputerProjects;
import uoc.ds.pr.exceptions.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.function.BiConsumer;


public class CSVUtil {

    public static CSVParser getCVSParser(String filePath) {

        CSVParser csvParser = null;
        try {
//            System.out.println(filePath);
            InputStream inputStream = CSVUtil.class.getResourceAsStream(filePath);
            if (inputStream == null) {
                throw new FileNotFoundException("Resource not found: " + filePath);
            }

            Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
            csvParser = new CSVParser(reader, CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return csvParser;
    }

    public static void processRows(String csvFile, String[] fields,
                                   ComputerProjects computerProjects,
                                   BiConsumer<CSVRecord, ComputerProjects> addFunction) throws DSException {
        CSVParser csvParser = getCVSParser(csvFile);
        for (CSVRecord record : csvParser) {
            addFunction.accept(record, computerProjects);
        }
    }

    public static void processRowsPR3(String csvFile, String[] fields,
                                    ComputerProjectsPR3 computerProjects,
                                    BiConsumer<CSVRecord, ComputerProjectsPR3> addFunction) throws DSException {
        CSVParser csvParser = getCVSParser(csvFile);
        for (CSVRecord record : csvParser) {
            addFunction.accept(record, computerProjects);
        }
    }

    public static void addOperators(ComputerProjectsPR3 computerProjects) throws DSException {
        processRowsPR3("/operators.csv",
                new String[]{"operatorId", "name", "surname", "address","categoryId"},
                computerProjects,
                (record, cp) -> {
                    try {
                        cp.addOperator(
                                record.get("operatorId"),
                                record.get("name"),
                                record.get("surname"),
                                record.get("address"),
                                record.get("categoryId")
                        );
                    } catch (CategoryNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (OperatorHasAssignedOrAcceptedTasksException e) {
                        throw new RuntimeException(e);
                    } catch (CategoryMismatchException e) {
                        throw new RuntimeException(e);
                    }
                }
        );
    }

    public static void addCoordinators(ComputerProjects computerProjects) throws DSException {
        processRows("/coordinators.csv",
                new String[]{"coordinatorId", "name", "surname", "address"},
                computerProjects,
                (record, cp) -> cp.addCoordinator(
                        record.get("coordinatorId"),
                        record.get("name"),
                        record.get("surname"),
                        record.get("address")
                )
        );
    }

    public static void addProjects(ComputerProjectsPR3 computerProjects)  throws DSException {
        processRowsPR3("/projects.csv",
                new String[]{"projectId", "name", "clientId","departmentId"},
                computerProjects,
                (record, cp) -> cp.addProject(
                        record.get("projectId"),
                        record.get("name"),
                        record.get("clientId"),
                        record.get("departmentId")));
    }

    public static void addTasksPlus(ComputerProjects computerProjects)  throws DSException {
        processRows("/tasks-plus.csv",
                new String[]{"taskId", "projectId", "categoryId","urgencyLevel", "urgencyLevel",
                        "plannedStart", "plannedEnd", "description"},
                computerProjects,
                (record, cp) -> {
                    try {
                        cp.registerTaskInProject(
                                record.get("taskId"),
                                record.get("projectId"),
                                record.get("categoryId"),
                                UrgencyLevel.fromLevel(record.get("urgencyLevel")),
                                DateUtils.createLocalDate(record.get("plannedStart")),
                                DateUtils.createLocalDate(record.get("plannedEnd")),
                                record.get("description"));
                    } catch (ProjectNotFoundException | InvalidDateRangeException e) {
                        throw new RuntimeException(e);
                    }
                });
    }


    public static void addTasks(ComputerProjects computerProjects)  throws DSException {
        processRows("/tasks.csv",
                new String[]{"taskId", "projectId", "categoryId","urgencyLevel", "urgencyLevel",
                        "plannedStart", "plannedEnd", "description"},
                computerProjects,
                (record, cp) -> {
                    try {
                        cp.registerTaskInProject(
                                record.get("taskId"),
                                record.get("projectId"),
                                record.get("categoryId"),
                                UrgencyLevel.fromLevel(record.get("urgencyLevel")),
                                DateUtils.createLocalDate(record.get("plannedStart")),
                                DateUtils.createLocalDate(record.get("plannedEnd")),
                                record.get("description"));
                    } catch (ProjectNotFoundException | InvalidDateRangeException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    public static void addCategories(ComputerProjectsPR3 computerProjects)  throws DSException {
        processRowsPR3("/categories.csv",
                new String[]{"categoryId", "name"},
                computerProjects,
                (record, cp) -> {
                    cp.addCategory(
                            record.get("categoryId"),
                            record.get("name"));
                });
    }

    public static void addClients(ComputerProjectsPR3 computerProjects)  throws DSException {
        processRowsPR3("/clients.csv",
                new String[]{"clientId", "name", "phone"},
                computerProjects,
                (record, cp) -> {
                    cp.addClient(
                            record.get("clientId"),
                            record.get("name"),
                            record.get("phone")
                            );
                });
    }


    public static void addDepartments(ComputerProjectsPR3 computerProjects)  throws DSException {
        processRowsPR3("/departments.csv",
                new String[]{"departmentId", "name", "coordinatorId"},
                computerProjects,
                (record, cp) -> {
                    try {
                        cp.addDepartment(
                                record.get("departmentId"),
                                record.get("name"),
                                record.get("coordinatorId"));
                    } catch (CoordinatorNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    public static void assignOperator2Departments(ComputerProjectsPR3 computerProjects)  throws DSException {
        processRowsPR3("/operator_department.csv",
                new String[]{"operatorId", "departmentId"},
                computerProjects,
                (record, cp) -> {
                    try {
                        cp.assignOperatorToDepartment(
                                record.get("operatorId"),
                                record.get("departmentId"));
                    } catch (DepartmentNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (OperatorNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (OperatorHasAssignedOrAcceptedTasksException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

}

