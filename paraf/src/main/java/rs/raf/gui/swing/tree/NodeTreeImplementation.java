package rs.raf.gui.swing.tree;

import lombok.NonNull;
import rs.raf.gui.swing.tree.controller.TreeClearSelectionListener;
import rs.raf.gui.swing.tree.controller.TreeDoubleClickListener;
import rs.raf.gui.swing.tree.model.NodeTreeItem;
import rs.raf.gui.swing.tree.view.NodeTreeView;
import rs.raf.model.Subscriber;
import rs.raf.model.node.NodeComponent;
import rs.raf.model.node.NodeComposite;
import rs.raf.model.node.NodeManager;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import java.util.List;

public final class NodeTreeImplementation implements NodeTree, Subscriber
{
    private DefaultTreeModel treeModel;
    private NodeTreeItem rootItem;
    private NodeTreeView view;

    public NodeTreeImplementation(@NonNull NodeManager nodeManager)
    {
        nodeManager.addSubscriber(this);
    }

    @Override
    public NodeTreeView generateTree(@NonNull NodeComposite root)
    {
        this.rootItem = new NodeTreeItem(root);
        this.treeModel = new DefaultTreeModel(rootItem);
        this.view = new NodeTreeView(treeModel);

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

    @Override
    public void update()
    {
        if (rootItem == null)
            return;
        syncChildren(rootItem);
    }

    private void syncChildren(NodeTreeItem parent)
    {
        List<NodeComponent> children = parent.getNode().getChildren();
        removeStaleItems(parent, children);

        for (int i = 0; i < children.size(); i++)
        {
            NodeTreeItem item = findItem(parent, children.get(i));

            if (item == null)
            {
                item =new NodeTreeItem(children.get(i));
                treeModel.insertNodeInto(item, parent, i);
                view.scrollPathToVisible(new TreePath(item.getPath()));
            }
            else
            {
                syncChildren(item);
            }
        }
    }

    private NodeTreeItem findItem(NodeTreeItem parent, NodeComponent node)
    {
        for (int i = 0; i < parent.getChildCount(); i++)
        {
            NodeTreeItem child = (NodeTreeItem) parent.getChildAt(i);

            if (child.getNode() == node)
                return child;
        }

        return null;
    }

    private void removeStaleItems(NodeTreeItem parent, List<NodeComponent> children)
    {
        for (int i = parent.getChildCount() -1; i >= 0; i--)
        {
            NodeTreeItem child = (NodeTreeItem)parent.getChildAt(i);

            if (!children.contains(child.getNode()))
            {
                treeModel.removeNodeFromParent(child);
            }
        }
    }
}
