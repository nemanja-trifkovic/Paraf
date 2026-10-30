package rs.raf.gui.swing.editor;

import rs.raf.controller.TextController;
import rs.raf.model.node.Document;

import javax.swing.*;
import java.awt.*;

public final class DocumentTab extends JPanel
{
    private final JTextArea textArea = new JTextArea();

    public DocumentTab(Document document)
    {
        setLayout(new BorderLayout());

        textArea.setFont(new Font(document.isMonospaced() ? Font.MONOSPACED : Font.SANS_SERIF,Font.PLAIN,14));
        textArea.setLineWrap(document.isLineWrap());
        textArea.setWrapStyleWord(document.isLineWrap());

        textArea.setText(document.getContent());

        add(new JScrollPane(textArea),BorderLayout.CENTER);

        new TextController(document,textArea);
    }
}