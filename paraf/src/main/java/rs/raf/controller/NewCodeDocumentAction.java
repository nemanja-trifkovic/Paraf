package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.CodeDocument;
import rs.raf.model.node.Document;
import rs.raf.model.node.Project;

import java.awt.event.ActionEvent;

public final class NewCodeDocumentAction extends ParafAbstractAction
{
    public NewCodeDocumentAction()
    {
        super("New Code Document", "Creates a code document");
    }

    @Override
    protected void perform(ActionEvent event)
    {
        ApplicationFramework app = ApplicationFramework.getInstance();
        Project project = app.getProject();
        Document document = new CodeDocument(project.nextDefaultName(CodeDocument.BASE_NAME));
        project.addDocument(project.getRoot(), document);
        MainFrame.getInstance().getEditorPanel().openDocument(document);
        app.getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}
