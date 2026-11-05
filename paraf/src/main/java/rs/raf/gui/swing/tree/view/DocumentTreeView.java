package rs.raf.gui.swing.tree.view;

import lombok.NonNull;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

public final class DocumentTreeView extends JTree
{
    public DocumentTreeView(@NonNull DefaultTreeModel model)
    {
        super(model);
        setShowsRootHandles(true);
        setRowHeight(28);
        setCellRenderer(new NodeTreeCellRenderer());
    }
}
