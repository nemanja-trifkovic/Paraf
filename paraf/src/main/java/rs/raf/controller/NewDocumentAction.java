package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.*;

import java.awt.event.ActionEvent;

public final class NewDocumentAction extends ParafAbstractAction
{
    public NewDocumentAction()
    {
        super("New Document", "Creates a plain text document");
    }

    @Override
    protected void perform(ActionEvent event)
    {
        ApplicationFramework app = ApplicationFramework.getInstance();
        Project project = app.getProject();
        MainFrame mainFrame = MainFrame.getInstance();

        NodeComponent selected = mainFrame.getTreePanel().getSelectedNode();
        Folder target = project.resolveTargetFolder(selected);

        Document document = new PlainDocument(project.nextDefaultName(PlainDocument.BASE_NAME));
        project.addDocument(target, document);

        mainFrame.getEditorPanel().openDocument(document);
        app.getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}
