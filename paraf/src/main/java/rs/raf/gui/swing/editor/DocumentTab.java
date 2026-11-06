package rs.raf.gui.swing.editor;

import rs.raf.controller.TextController;
import rs.raf.gui.swing.ParafTheme;
import rs.raf.model.node.Document;

import javax.swing.*;
import java.awt.*;

public final class DocumentTab extends JPanel
{
    public DocumentTab(Document document)
    {
        setLayout(new BorderLayout());

        JTextArea textArea = getTextArea(document);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(ParafTheme.EDITOR_BACKGROUND);
        add(scrollPane, BorderLayout.CENTER);

        textArea.getDocument().addDocumentListener(new TextController(document,textArea));
    }

    private static JTextArea getTextArea(Document document)
    {
        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font(document.isMonospaced() ? Font.MONOSPACED : Font.SANS_SERIF,Font.PLAIN,14));
        textArea.setLineWrap(document.isLineWrap());
        textArea.setWrapStyleWord(document.isLineWrap());
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        textArea.setBackground(ParafTheme.EDITOR_BACKGROUND);
        textArea.setForeground(ParafTheme.EDITOR_TEXT);
        textArea.setCaretColor(ParafTheme.EDITOR_CARET);
        textArea.setText(document.getContent());
        return textArea;
    }
}