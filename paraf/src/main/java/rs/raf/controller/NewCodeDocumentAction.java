package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.*;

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
        MainFrame mainFrame = MainFrame.getInstance();

        NodeComponent selected = mainFrame.getTreePanel().getSelectedNode();
        Folder target = project.resolveTargetFolder(selected);

        Document document = new CodeDocument(project.nextDefaultName(CodeDocument.BASE_NAME));
        project.addDocument(target, document);

        mainFrame.getEditorPanel().openDocument(document);
        app.getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}
