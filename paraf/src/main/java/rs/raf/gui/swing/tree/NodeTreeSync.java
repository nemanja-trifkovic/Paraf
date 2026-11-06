package rs.raf.gui.swing.tree;

import lombok.NonNull;
import rs.raf.gui.swing.tree.model.NodeTreeItem;
import rs.raf.gui.swing.tree.view.NodeTreeView;
import rs.raf.model.Subscriber;
import rs.raf.model.node.NodeComponent;

import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import java.util.List;

final class NodeTreeSync implements Subscriber
{
    private NodeTreeItem rootItem;
    private DefaultTreeModel treeModel;
    private NodeTreeView view;

    void initialize(@NonNull NodeTreeItem rootItem, @NonNull NodeTreeView view)
    {
        this.rootItem = rootItem;
        this.treeModel = (DefaultTreeModel) view.getModel();
        this.view = view;
    }

    @Override
    public void update()
    {
        if(rootItem != null)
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
