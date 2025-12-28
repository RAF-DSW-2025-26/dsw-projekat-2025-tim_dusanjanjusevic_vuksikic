package raf.graffito.dsw.controller;


import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.commands.PasteElementCommand;

@Getter
@Setter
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
    private RedoAction redoAction;
    private UndoAction undoAction;
    private CopyAction copyAction;
    private PasteAction pasteAction;
    private LoadImagesAction loadImagesAction;
    private OpenProjectAction openProjectAction;
    private SaveProjectAction saveProjectAction;
    private SaveAsProjectAction saveAsProjectAction;
    private SaveTemplateAction saveTemplateAction;
    private LoadTemplateAction loadTemplateAction;
    private SwitchCheckSpaceStrategyAction switchCheckSpaceStrategyAction;
    private SetAddTextModeAction setAddTextModeAction;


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
        this.redoAction = new RedoAction();
        this.undoAction = new UndoAction();
        this.copyAction = new CopyAction();
        this.pasteAction = new PasteAction();
        this.loadImagesAction = new LoadImagesAction();
        this.openProjectAction = new OpenProjectAction();
        this.saveProjectAction = new SaveProjectAction();
        this.saveAsProjectAction = new SaveAsProjectAction();
        this.saveTemplateAction = new SaveTemplateAction();
        this.loadTemplateAction = new LoadTemplateAction();
        this.switchCheckSpaceStrategyAction = new SwitchCheckSpaceStrategyAction();
        this.setAddTextModeAction = new SetAddTextModeAction();
    }

}
