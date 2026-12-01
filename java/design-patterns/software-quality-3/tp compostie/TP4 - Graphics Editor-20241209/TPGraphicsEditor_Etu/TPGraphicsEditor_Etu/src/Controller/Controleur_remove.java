package Controller;

import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

public class Controleur_remove {
    private JTree jTree_Objects;

    public Controleur_remove(JTree jTree_Objects) {
        this.jTree_Objects = jTree_Objects;
    }

    public void control() {
        TreePath[] selectedPaths = jTree_Objects.getSelectionPaths();
        if (selectedPaths != null) {
            DefaultTreeModel model = (DefaultTreeModel) jTree_Objects.getModel();
            for (TreePath chemin : selectedPaths) {
                DefaultMutableTreeNode node = (DefaultMutableTreeNode) chemin.getLastPathComponent();
                model.removeNodeFromParent(node);
            }
        } else {
            System.out.println("Don't Panik , contol dans control_remove");
        }
    }
}