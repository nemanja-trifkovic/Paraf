package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.Document;
import rs.raf.model.node.PlainDocument;
import rs.raf.model.node.Project;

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
        Document document = new PlainDocument(project.nextDefaultName(PlainDocument.BASE_NAME));
        project.addDocument(project.getRoot(), document);
        MainFrame.getInstance().getEditorPanel().openDocument(document);
        app.getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}
