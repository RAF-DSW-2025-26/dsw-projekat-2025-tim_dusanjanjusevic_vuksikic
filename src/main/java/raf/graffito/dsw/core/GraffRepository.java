package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

public class GraffRepository {
    private final Workspace workspace;
    private final List<RepositorySubscriber> subscribers = new ArrayList<>();
    private Project selectedProject;
    private Presentation selectedPresentation;

    public GraffRepository(Workspace workspace) {
        this.workspace = workspace;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void subscribe(RepositorySubscriber subscriber) {
        if (subscriber == null || subscribers.contains(subscriber)) {
            return;
        }
        subscribers.add(subscriber);
    }

    public void unsubscribe(RepositorySubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void selectProject(Project project) {
        if (project == null) {
            return;
        }
        selectedProject = project;
        selectedPresentation = null;
        notifySubscribers();
    }

    public void selectPresentation(Project project, Presentation presentation) {
        if (project == null || presentation == null) {
            return;
        }
        selectedProject = project;
        selectedPresentation = presentation;
        notifySubscribers();
    }

    public Project getSelectedProject() {
        return selectedProject;
    }

    public Presentation getSelectedPresentation() {
        return selectedPresentation;
    }

    private void notifySubscribers() {
        for (RepositorySubscriber subscriber : new ArrayList<>(subscribers)) {
            subscriber.onRepositoryChanged(this);
        }
    }
}

