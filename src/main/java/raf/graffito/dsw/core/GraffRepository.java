package raf.graffito.dsw.core;

import java.util.List;

public class GraffRepository {
    private Workspace workspace;

    public GraffRepository(Workspace workspace) {
        this.workspace = workspace;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

}
