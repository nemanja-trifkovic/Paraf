package rs.raf.gui.swing.editor;

import lombok.NonNull;
import rs.raf.model.node.Document;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class EditorPanel extends JPanel
{
    private final JTabbedPane tabs = new JTabbedPane();
    private final Map<Document,DocumentTab> openTabs = new HashMap<>();

    public EditorPanel()
    {
        super(new BorderLayout());
        add(tabs,BorderLayout.CENTER);
    }

    public void openDocument(@NonNull Document document)
    {
        DocumentTab tab = openTabs.get(document);
        if(tab == null)
        {
            tab = new DocumentTab(document);
            openTabs.put(document,tab);
            tabs.addTab(document.getName(),tab);
        }
        tabs.setSelectedComponent(tab);
    }
}
