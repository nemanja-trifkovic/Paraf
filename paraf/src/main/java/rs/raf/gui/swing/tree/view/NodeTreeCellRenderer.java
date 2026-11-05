package rs.raf.gui.swing.tree.view;

import rs.raf.gui.swing.tree.model.NodeTreeItem;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class NodeTreeCellRenderer extends DefaultTreeCellRenderer
{
    private final Map<String, Icon> cache = new HashMap<>();
    private final Icon fallback = UIManager.getIcon("Tree.leafIcon");

    @Override
    public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus)
    {
        super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);

        if(value instanceof NodeTreeItem treeItem)
        {
            String key = treeItem.getNode().getIconKey();
            setIcon(cache.computeIfAbsent(key,this::loadIcon));
        }

        return this;
    }

    private Icon loadIcon(String key)
    {
        URL url = getClass().getResource("/images/"+key+".png");

        if(url != null)
            return new ImageIcon(url);

        System.err.println("Missing: /images/" + key + ".png");
        return fallback;
    }
}
