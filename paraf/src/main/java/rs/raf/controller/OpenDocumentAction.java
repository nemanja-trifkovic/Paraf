package rs.raf.controller;

import rs.raf.gui.swing.MainFrame;
import rs.raf.model.node.Document;
import rs.raf.model.node.NodeComponent;

import java.awt.event.ActionEvent;

public final class OpenDocumentAction extends ParafAbstractAction
{
    public OpenDocumentAction()
    {
        super("Open Document", "Opens selected document in editor tab");
    }

    @Override
    protected void perform(ActionEvent event)
    {
        MainFrame mainFrame = MainFrame.getInstance();
        NodeComponent selected = mainFrame.getTreePanel().getSelectedNode();

        if(selected == null)
            return;

        Document document = selected.asDocument();

        if(document != null)
            mainFrame.getEditorPanel().openDocument(document);
    }
}
