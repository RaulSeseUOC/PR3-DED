package uoc.ds.pr;


import uoc.ds.pr.exceptions.DSException;
import uoc.ds.pr.pr3.ComputerProjectsPR3;

import static uoc.ds.pr.util.CSVUtil.*;

public class FactoryComputerProjects {

    public static ComputerProjectsPR3 getComputerProjects() throws DSException {
        ComputerProjectsPR3 computerProjects;
        computerProjects = new ComputerProjectsPR3Impl();

        addCategories(computerProjects);
        addOperators(computerProjects);
        addCoordinators(computerProjects);

        return computerProjects;
    }



}