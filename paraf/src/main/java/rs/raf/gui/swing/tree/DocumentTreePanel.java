package rs.raf.gui.swing.tree;

import lombok.NonNull;
import rs.raf.gui.swing.ParafTheme;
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

public final class DocumentTreePanel extends JPanel implements Subscriber
{
    private final Project project;
    private final DocumentTreeView view;

    public DocumentTreePanel(@NonNull Project project)
    {
        this.project = project;
        this.view = new DocumentTreeView(new DefaultTreeModel((new NodeTreeItem(project.getRoot()))));
        setLayout(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(view);
        scrollPane.getViewport().setBackground(ParafTheme.PRIMARY);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        project.addSubscriber(this);

        refreshTree();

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
        refreshTree();
    }

    private void refreshTree()
    {
        NodeComponent selected = getSelectedNode();
        view.setModel(new DefaultTreeModel(new NodeTreeItem(project.getRoot())));

        for(int i = 0; i < view.getRowCount(); i++)
        {
            view.expandRow(i);
        }

        if(selected != null)
        {
            TreePath path = findPathForNode(view, selected);

            if(path != null)
            {
                view.setSelectionPath(path);
                view.scrollPathToVisible(path);
            }
        }
    }

    public NodeComponent getSelectedNode()
    {
        Object selected = view.getLastSelectedPathComponent();

        if(selected instanceof NodeTreeItem treeItem)
            return treeItem.getNode();

        return null;
    }

    private TreePath findPathForNode(JTree tree, NodeComponent target)
    {
        NodeTreeItem root = (NodeTreeItem)tree.getModel().getRoot();
        return findPathRecursive(root, target, new TreePath(root));
    }

    private TreePath findPathRecursive(NodeTreeItem current, NodeComponent target, TreePath path)
    {
        if(current.getNode() == target)
            return path;

        for (int i = 0; i < current.getChildCount(); i++)
        {
            NodeTreeItem child = (NodeTreeItem) current.getChildAt(i);

            TreePath found = findPathRecursive(child, target, path.pathByAddingChild(child));

            if (found != null)
                return found;
        }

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
