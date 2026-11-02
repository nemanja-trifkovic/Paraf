package rs.raf.gui.swing;

import lombok.experimental.UtilityClass;

import javax.swing.*;
import java.awt.*;

@UtilityClass
public class ParafTheme
{
    public final Color PRIMARY = new Color(0x0A5CA8);
    public final Color PRIMARY_LIGHT = new Color(0xECECED);
    public final Color TEXT = new Color(0x1A1A1A);
    public final Color TEXT_INVERSE  = Color.WHITE;

    public final Color EDITOR_BACKGROUND = new Color(0x777777);
    public final Color EDITOR_TEXT = Color.WHITE;
    public final Color EDITOR_CARET = Color.WHITE;

    public void install()
    {
        UIManager.put("Panel.background", PRIMARY);
        UIManager.put("OptionPane.background", PRIMARY);
        UIManager.put("MenuBar.background", PRIMARY);
        UIManager.put("Menu.selectionBackground", PRIMARY_LIGHT);
        UIManager.put("MenuItem.selectionBackground", PRIMARY_LIGHT);
        UIManager.put("Tree.background", PRIMARY);
        UIManager.put("Tree.selectionBackground", PRIMARY_LIGHT);
        UIManager.put("Tree.selectionForeground", TEXT);
        UIManager.put("Tree.textForeground", Color.WHITE);
        UIManager.put("Tree.textBackground", PRIMARY);
        UIManager.put("TabbedPane.tabAreaBackground", PRIMARY);
        UIManager.put("ToolBar.background", PRIMARY_LIGHT);
        UIManager.put("SplitPane.background", PRIMARY_LIGHT);
        UIManager.put("Tree.textForeground", TEXT_INVERSE);
    }
}