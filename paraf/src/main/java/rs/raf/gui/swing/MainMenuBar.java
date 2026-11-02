package rs.raf.gui.swing;

import lombok.NonNull;
import rs.raf.controller.ActionManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public final class MainMenuBar extends JMenuBar
{
    private static final String FILE_MENU_TITLE = "File";

    public MainMenuBar(@NonNull ActionManager actionManager)
    {
        JMenu fileMenu = new JMenu(FILE_MENU_TITLE);
        fileMenu.setForeground(ParafTheme.TEXT_INVERSE);
        fileMenu.setMnemonic(KeyEvent.VK_F);

        fileMenu.add(new JMenuItem(actionManager.getNewDocumentAction()));
        fileMenu.add(new JMenuItem(actionManager.getNewCodeDocumentAction()));
        fileMenu.add(new JMenuItem(actionManager.getNewFolderAction()));
        fileMenu.addSeparator();
        fileMenu.add(new JMenuItem(actionManager.getExitAction()));

        add(fileMenu);
    }
}