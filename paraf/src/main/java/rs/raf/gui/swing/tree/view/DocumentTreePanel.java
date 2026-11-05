package rs.raf.gui.swing.tree.view;

import lombok.NonNull;
import rs.raf.gui.swing.ParafTheme;
import rs.raf.gui.swing.tree.model.NodeTreeItem;
import rs.raf.model.Subscriber;
import rs.raf.model.node.NodeComponent;
import rs.raf.model.node.Project;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public final class DocumentTreePanel extends JPanel implements Subscriber
{
    private final DefaultTreeModel treeModel;
    private final DocumentTreeView view;

    public DocumentTreePanel(@NonNull Project project)
    {
        NodeTreeItem rootItem = new NodeTreeItem(project.getRoot());
        this.treeModel = new DefaultTreeModel(rootItem);
        this.view = new DocumentTreeView(treeModel);

        setLayout(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(view);
        scrollPane.getViewport().setBackground(ParafTheme.PRIMARY);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        project.addSubscriber(this);
        view.expandPath(new TreePath(rootItem));

        view.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mousePressed(MouseEvent e)
            {
                if(view.getPathForLocation(e.getX(),e.getY()) == null)
                    view.clearSelection();
            }
        });
    }

    @Override
    public void update()
    {
        syncChildren((NodeTreeItem)treeModel.getRoot());
    }

    private void syncChildren(NodeTreeItem parent)
    {
        List<NodeComponent> children = parent.getNode().getChildren();

        removeStaleItems(parent,children);

        for (int i = 0; i < children.size(); i++)
        {
            NodeTreeItem item = findItem(parent, children.get(i));

            if (item == null)
            {
                item = new NodeTreeItem(children.get(i));
                treeModel.insertNodeInto(item, parent, i);
                view.scrollPathToVisible(new TreePath(item.getPath()));
            }
            else
            {
                syncChildren(item);
            }
        }
    }

    private void removeStaleItems(NodeTreeItem parent, List<NodeComponent> children)
    {
        for (int i = parent.getChildCount() - 1; i >= 0; i--)
        {
            NodeTreeItem child = (NodeTreeItem)parent.getChildAt(i);

            if (!children.contains(child.getNode()))
                treeModel.removeNodeFromParent(child);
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

    public NodeComponent getSelectedNode()
    {
        Object selected = view.getLastSelectedPathComponent();

        if(selected instanceof NodeTreeItem treeItem)
            return treeItem.getNode();

        return null;
    }

    public void setDoubleClickAction(Action action)
    {
        view.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                if(e.getClickCount() == 2 && view.getPathForLocation(e.getX(),e.getY()) != null)
                    action.actionPerformed(new ActionEvent(view,ActionEvent.ACTION_PERFORMED,"open"));
            }
        });
    }
}
