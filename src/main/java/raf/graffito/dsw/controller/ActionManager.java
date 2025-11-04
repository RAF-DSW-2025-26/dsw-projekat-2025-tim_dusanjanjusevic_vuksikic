package raf.graffito.dsw.controller;

import lombok.Getter;

@Getter
public class ActionManager {

    private ExitAction exitAction;
    private AboutUsAction aboutUsAction;
    private NewNodeAction newNodeAction;
    private RenameNodeAction renameNodeAction;

    public ActionManager() {
        this.exitAction = new ExitAction();
        this.aboutUsAction = new AboutUsAction();
        this.newNodeAction = new NewNodeAction();
        this.renameNodeAction = new RenameNodeAction();
    }

}
