package rs.raf.controller;

import lombok.NonNull;
import rs.raf.model.node.Document;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TextController implements DocumentListener
{
    private final Document document;
    private final JTextArea textArea;

    public TextController(@NonNull Document document, @NonNull JTextArea textArea)
    {
        this.document = document;
        this.textArea = textArea;

        textArea.setText(document.getContent());
        textArea.getDocument().addDocumentListener(this);
    }

    @Override
    public void insertUpdate(DocumentEvent e)
    {
        transfer();
    }

    @Override
    public void removeUpdate(DocumentEvent e)
    {
        transfer();
    }

    @Override
    public void changedUpdate(DocumentEvent e)
    {
        transfer();
    }

    private void transfer()
    {
        document.setContent(textArea.getText());
    }
}
