package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.Folder;
import rs.raf.model.node.NodeComponent;
import rs.raf.model.node.Project;

import java.awt.event.ActionEvent;

public final class NewFolderAction extends ParafAbstractAction
{
    public NewFolderAction()
    {
        super("New Folder", "Creates a new folder");
    }

    @Override
    protected void perform(ActionEvent event)
    {
        ApplicationFramework app = ApplicationFramework.getInstance();
        Project project = app.getProject();
        MainFrame mainFrame = MainFrame.getInstance();

        NodeComponent selected = mainFrame.getTreePanel().getSelectedNode();
        Folder target = project.resolveTargetFolder(selected);

        Folder folder = new Folder(project.nextDefaultName(Folder.BASE_NAME));
        project.addFolder(target, folder);

        app.getHistory().addEntry("Created folder \"" + folder.getName() + "\"");
    }
}