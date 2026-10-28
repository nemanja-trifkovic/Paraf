package rs.raf.controller;

import lombok.NonNull;

import javax.swing.*;
import java.awt.event.ActionEvent;

public abstract class ParafAbstractAction extends AbstractAction
{
    public ParafAbstractAction(@NonNull String name, @NonNull String description)
    {
        super(name);
        putValue(SHORT_DESCRIPTION, description);
    }

    protected abstract void perform(ActionEvent event);

    @Override
    public void actionPerformed(ActionEvent event)
    {
        try
        {
            perform(event);
        }
        catch (Exception ex)
        {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Message Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}