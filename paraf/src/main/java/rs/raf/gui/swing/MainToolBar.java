package rs.raf.gui.swing;

import rs.raf.controller.ActionManager;

import javax.swing.*;

public class MainToolBar extends JToolBar
{
    public MainToolBar(ActionManager actionManager)
    {
        add(actionManager.getNewDocumentAction());
        add(actionManager.getNewCodeDocumentAction());
        add(actionManager.getNewFolderAction());
        add(actionManager.getExitAction());

        setFloatable(false);
    }
}