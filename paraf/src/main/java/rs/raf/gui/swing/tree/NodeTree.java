package rs.raf.gui.swing.tree;

import rs.raf.gui.swing.tree.view.NodeTreeView;
import rs.raf.model.node.NodeComponent;
import rs.raf.model.node.NodeComposite;

import javax.swing.*;

public interface NodeTree
{
    NodeTreeView generateTree(NodeComposite root);
    NodeComponent getSelectedNode();
    void setDoubleClickAction(Action action);
}
