package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.GraffNode;
import raf.graffito.dsw.core.GraffNodeComposite;
import raf.graffito.dsw.core.GraffRepository;
import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Project;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.Workspace;

import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class WorkspaceTree extends JTree{
    private final GraffRepository repository;

    public WorkspaceTree(GraffRepository repository) {
        this.repository = repository;
        Workspace workspace = repository != null ? repository.getWorkspace() : null;
        DefaultMutableTreeNode rootNode = workspace != null
                ? buildNode(workspace)
                : new DefaultMutableTreeNode("Workspace");
        setModel(new DefaultTreeModel(rootNode));
        setRootVisible(true);
        setShowsRootHandles(true);
        getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        expandAll();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                    handleDoubleClick(e);
                }
            }
        });
    }

    private void handleDoubleClick(MouseEvent e) {
        if (repository == null) {
            return;
        }
        TreePath path = getPathForLocation(e.getX(), e.getY());
        if (path == null) {
            return;
        }
        Object lastComponent = ((DefaultMutableTreeNode) path.getLastPathComponent()).getUserObject();
        if (!(lastComponent instanceof GraffNode)) {
            return;
        }
        GraffNode node = (GraffNode) lastComponent;
        if (node instanceof Workspace) {
            ApplicationFramework.getInstance().getMessageGenerator().info("Odaberite projekat ili prezentaciju.");
            return;
        }
        if (node instanceof Project project) {
            repository.selectProject(project);
            return;
        }
        if (node instanceof Presentation presentation) {
            DefaultMutableTreeNode parentNode = (DefaultMutableTreeNode) ((DefaultMutableTreeNode) path.getLastPathComponent()).getParent();
            if (parentNode != null && parentNode.getUserObject() instanceof Project project) {
                repository.selectPresentation(project, presentation);
            }
            return;
        }
        if (node instanceof Slide) {
            ApplicationFramework.getInstance().getMessageGenerator().info("Slajd nije moguće otvoriti iz ovog prikaza.");
        }
    }

    private DefaultMutableTreeNode buildNode(GraffNode node) {
        WorkspaceTreeNode treeNode = new WorkspaceTreeNode(node);
        if (node instanceof GraffNodeComposite composite) {
            for (GraffNode child : composite.getChildren()) {
                treeNode.add(buildNode(child));
            }
        }
        return treeNode;
    }

    private void expandAll() {
        for (int i = 0; i < getRowCount(); i++) {
            expandRow(i);
        }
    }

    private static class WorkspaceTreeNode extends DefaultMutableTreeNode {
        public WorkspaceTreeNode(GraffNode userObject) {
            super(userObject);
        }

        @Override
        public String toString() {
            Object userObject = getUserObject();
            if (userObject instanceof GraffNode node) {
                return node.getName();
            }
            return super.toString();
        }
    }

    //test
}
