package raf.graffito.dsw.controller;

public class ActionManager {

    private ExitAction exitAction;
    private AboutUsAction aboutUsAction;
    private NewNodeAction newNodeAction;
    private RenameNodeAction renameNodeAction;
    private DeleteNodeAction deleteNodeAction;
    private SetSelectModeAction setSelectModeAction;
    private SetAddLogoModeAction setAddLogoModeAction;
    private SetMoveModeAction setMoveModeAction;
    private SetDeleteModeAction setDeleteModeAction;
    private SetResizeModeAction setResizeModeAction;
    private RotateLeftAction rotateLeftAction;
    private RotateRightAction rotateRightAction;


    public ActionManager() {
        this.exitAction = new ExitAction();
        this.aboutUsAction = new AboutUsAction();
        this.newNodeAction = new NewNodeAction();
        this.renameNodeAction = new RenameNodeAction();
        this.deleteNodeAction = new DeleteNodeAction();
        this.setSelectModeAction = new SetSelectModeAction();
        this.setAddLogoModeAction = new SetAddLogoModeAction();
        this.setMoveModeAction = new SetMoveModeAction();
        this.setDeleteModeAction = new SetDeleteModeAction();
        this.setResizeModeAction = new SetResizeModeAction();
        this.rotateLeftAction = new RotateLeftAction();
        this.rotateRightAction = new RotateRightAction();
    }


    public ExitAction getExitAction() {
        return exitAction;
    }

    public AboutUsAction getAboutUsAction() {
        return aboutUsAction;
    }

    public NewNodeAction getNewNodeAction() {
        return newNodeAction;
    }

    public RenameNodeAction getRenameNodeAction() {
        return renameNodeAction;
    }

    public DeleteNodeAction getDeleteNodeAction() {
        return deleteNodeAction;
    }

    public SetSelectModeAction getSetSelectModeAction() {
        return setSelectModeAction;
    }

    public SetAddLogoModeAction getSetAddLogoModeAction() {
        return setAddLogoModeAction;
    }

    public SetMoveModeAction getSetMoveModeAction() {
        return setMoveModeAction;
    }

    public SetDeleteModeAction getSetDeleteModeAction() {
        return setDeleteModeAction;
    }

    public SetResizeModeAction getSetResizeModeAction() {
        return setResizeModeAction;
    }

    public RotateLeftAction getRotateLeftAction() {
        return rotateLeftAction;
    }

    public RotateRightAction getRotateRightAction() {
        return rotateRightAction;
    }
}
