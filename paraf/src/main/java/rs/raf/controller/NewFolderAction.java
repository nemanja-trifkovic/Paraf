package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.Folder;
import rs.raf.model.node.NodeComponent;
import rs.raf.model.node.NodeComposite;
import rs.raf.model.node.NodeManager;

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
        NodeManager nodeManager = app.getNodeManager();
        MainFrame mainFrame = MainFrame.getInstance();

        NodeComponent selected = mainFrame.getTreePanel().getSelectedNode();
        NodeComposite target = nodeManager.resolveTargetComposite(selected);

        Folder folder = new Folder(nodeManager.nextDefaultName(Folder.BASE_NAME));
        nodeManager.addFolder(target, folder);

        app.getHistory().addEntry("Created folder \"" + folder.getName() + "\"");
    }
}