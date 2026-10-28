package rs.raf.gui.swing;

import lombok.NonNull;
import rs.raf.controller.ActionManager;

import javax.swing.*;

public final class MainToolBar extends JToolBar
{
    public MainToolBar(@NonNull ActionManager actionManager)
    {
        add(actionManager.getNewDocumentAction());
        add(actionManager.getNewCodeDocumentAction());
        add(actionManager.getNewFolderAction());
        addSeparator();
        add(actionManager.getExitAction());

        setFloatable(false);
    }
}