package raf.graffito.dsw.core;

import java.util.List;
//
public interface GraffRepository {
    Workspace getWorkspace();
    ProjectFactory getProjectFactory();
    PresentationFactory getPresentationFactory();
}
