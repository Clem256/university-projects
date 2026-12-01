package Controller;

import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

public class ControleurGroup {
    private DefaultTreeModel treeModel;
    private int cpt = 1;
    public ControleurGroup(DefaultTreeModel treeModel) {
        this.treeModel = treeModel;
    }

    public void control(String val , TreePath[] selectionPaths , TreePath ungroupPath){
        if (val == "group"){
            group(selectionPaths);
        } else if (val == "ungroup") {
            ungroup(ungroupPath);
        }
        else {
            System.out.println("Error , Don't panik ");
        }

    }
    public void group(TreePath[] selectionPaths) {
      DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode("Group" + cpt);
      cpt +=1;
      for (TreePath chemin : selectionPaths){
          DefaultMutableTreeNode node = (DefaultMutableTreeNode) chemin.getLastPathComponent();
          if (node.getUserObject().toString().startsWith("Group")) {
              return;
          }
          defaultMutableTreeNode.add(node);
      }
      DefaultMutableTreeNode parent = (DefaultMutableTreeNode) selectionPaths[0].getParentPath().getLastPathComponent();
      parent.add(defaultMutableTreeNode);
      treeModel.reload();
    }
    public void ungroup(TreePath selectionPath) {
        DefaultMutableTreeNode groupNode = (DefaultMutableTreeNode) selectionPath.getLastPathComponent();
        if (groupNode == null){
            System.out.println("Erreur groupNode");
        }
        DefaultMutableTreeNode parentNode = (DefaultMutableTreeNode) groupNode.getParent();
        if (parentNode == null){
        }
        while (groupNode.getChildCount() > 0) {
            DefaultMutableTreeNode childNode = (DefaultMutableTreeNode) groupNode.getFirstChild();
            groupNode.remove(childNode);
            parentNode.insert(childNode, parentNode.getIndex(groupNode));
        }
        parentNode.remove(groupNode);
        treeModel.reload(parentNode);
    }
}