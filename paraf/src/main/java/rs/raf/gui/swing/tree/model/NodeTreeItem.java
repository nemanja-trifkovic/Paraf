package rs.raf.gui.swing.tree.model;

import lombok.Getter;
import rs.raf.model.node.NodeComponent;

import javax.swing.tree.DefaultMutableTreeNode;

@Getter
public final class NodeTreeItem extends DefaultMutableTreeNode
{
    private final NodeComponent node;

    public NodeTreeItem(NodeComponent node)
    {
        super(node);
        this.node = node;
        for (NodeComponent child : node.getChildren())
        {
            add(new NodeTreeItem(child));
        }
    }

    @Override
    public boolean isLeaf()
    {
        return node.isLeaf();
    }

    @Override
    public String toString()
    {
        return node.getName();
    }
}
