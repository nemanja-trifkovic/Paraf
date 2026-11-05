package rs.raf.gui.swing.tree.controller;

import lombok.NonNull;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class TreeClearSelectionListener extends MouseAdapter {
    private final JTree tree;

    public TreeClearSelectionListener(@NonNull JTree tree) {
        this.tree = tree;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if(tree.getPathForLocation(e.getX(),e.getY()) == null)
            tree.clearSelection();
    }
}
