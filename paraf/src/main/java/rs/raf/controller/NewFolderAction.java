package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.model.node.Folder;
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
        Folder folder = new Folder(project.nextDefaultName(Folder.BASE_NAME));
        project.addFolder(project.getRoot(), folder);
        app.getHistory().addEntry("Created folder \"" + folder.getName() + "\"");
    }
}