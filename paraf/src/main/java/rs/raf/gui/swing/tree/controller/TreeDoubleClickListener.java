package rs.raf.gui.swing.tree.controller;

import lombok.NonNull;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class TreeDoubleClickListener extends MouseAdapter {
    private final JTree tree;
    private final Action action;

    public TreeDoubleClickListener(@NonNull JTree tree,@NonNull Action action) {
        this.tree = tree;
        this.action = action;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getClickCount() == 2 && tree.getPathForLocation(e.getX(),e.getY()) != null)
            action.actionPerformed(new ActionEvent(tree,ActionEvent.ACTION_PERFORMED,"open"));
    }
}
