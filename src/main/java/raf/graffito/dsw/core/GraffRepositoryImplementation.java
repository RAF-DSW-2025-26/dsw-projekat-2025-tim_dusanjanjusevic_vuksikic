package raf.graffito.dsw.core;

import lombok.Getter;

@Getter
//
public class GraffRepositoryImplementation implements GraffRepository{

    private Workspace workspace;
    private ProjectFactory projectFactory;
    private PresentationFactory presentationFactory;

    public GraffRepositoryImplementation(Workspace workspace) {
        this.workspace = workspace;
        projectFactory = new ProjectFactory();
        presentationFactory = new PresentationFactory();
    }

    @Override
    public Workspace getWorkspace() {
        return workspace;
    }

    @Override
    public ProjectFactory getProjectFactory() {
        return projectFactory;
    }

    @Override
    public PresentationFactory getPresentationFactory() {
        return presentationFactory;
    }
}
