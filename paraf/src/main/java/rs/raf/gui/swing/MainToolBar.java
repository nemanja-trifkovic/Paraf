package rs.raf.gui.swing;

import lombok.NonNull;
import rs.raf.controller.ActionManager;

import javax.swing.*;
import java.awt.*;

public final class MainToolBar extends JToolBar
{
    public MainToolBar(@NonNull ActionManager actionManager)
    {
        add(actionManager.getNewDocumentAction());
        add(actionManager.getNewCodeDocumentAction());
        add(actionManager.getNewFolderAction());
        add(actionManager.getExitAction());

        setFloatable(false);

        for (Component component : getComponents())
        {
            if (component instanceof JButton btn)
            {
                btn.setBorderPainted(false);
                btn.setBackground(ParafTheme.PRIMARY_LIGHT);
                btn.setFocusPainted(false);
            }
        }
    }
}