package rs.raf.gui.swing.tree.view;

import lombok.NonNull;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

public final class NodeTreeView extends JTree
{
    public NodeTreeView(@NonNull DefaultTreeModel model)
    {
        super(model);

        setShowsRootHandles(true);
        setRowHeight(29);

        setCellRenderer(new NodeTreeCellRenderer());
    }
}
