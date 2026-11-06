package rs.raf.gui.swing.tree;

import lombok.NonNull;
import rs.raf.gui.swing.tree.controller.TreeClearSelectionListener;
import rs.raf.gui.swing.tree.controller.TreeDoubleClickListener;
import rs.raf.gui.swing.tree.model.NodeTreeItem;
import rs.raf.gui.swing.tree.view.NodeTreeView;
import rs.raf.model.node.NodeComponent;
import rs.raf.model.node.NodeComposite;
import rs.raf.model.node.NodeManager;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

public final class NodeTreeImplementation implements NodeTree
{
    private final NodeTreeSync treeSync = new NodeTreeSync();
    private NodeTreeView view;

    public NodeTreeImplementation(@NonNull NodeManager nodeManager)
    {
        nodeManager.addSubscriber(treeSync);
    }

    @Override
    public NodeTreeView generateTree(@NonNull NodeComposite root)
    {
        NodeTreeItem rootItem = new NodeTreeItem(root);
        this.view = new NodeTreeView(new DefaultTreeModel(rootItem));
        treeSync.initialize(rootItem,view);
        view.expandPath(new TreePath(rootItem));
        view.addMouseListener(new TreeClearSelectionListener(view));

        return view;
    }

    @Override
    public NodeComponent getSelectedNode()
    {
        if (view == null)
            return null;

        Object selected = view.getLastSelectedPathComponent();

        if (selected instanceof NodeTreeItem item)
            return item.getNode();

        return null;
    }

    @Override
    public void setDoubleClickAction(@NonNull Action action)
    {
        if (view != null)
            view.addMouseListener(new TreeDoubleClickListener(view, action));
    }
}
