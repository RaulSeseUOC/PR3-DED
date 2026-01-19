package uoc.ds.pr.pr3;

public interface ComputerProjectsHelperPR3  {
    int numCategories();

    Category getCategory(String categoryId);

    int numOperatorsByCategory(String categoryId);

    int numDepartments();

    Client getClient(String clientId);

    int numClients();

    Department getDepartment(String departementId);

    int numProjectsByClient(String clientId);

    int numProjectsByDepartment(String departmentId);

    int numOperatorsByDepartment(String departmentId);
}
