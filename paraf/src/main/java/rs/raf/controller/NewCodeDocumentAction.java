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
        NodeManager nodeManager = app.getNodeManager();
        MainFrame mainFrame = MainFrame.getInstance();

        NodeComponent selected = mainFrame.getTreePanel().getSelectedNode();
        NodeComposite target = nodeManager.resolveTargetComposite(selected);

        Document document = new CodeDocument(nodeManager.nextDefaultName(CodeDocument.BASE_NAME));
        nodeManager.addDocument(target, document);

        mainFrame.getEditorPanel().openDocument(document);
        app.getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}
