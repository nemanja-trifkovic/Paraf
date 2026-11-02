package rs.raf.controller;

import lombok.NonNull;
import rs.raf.gui.swing.MainFrame;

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
    public final void actionPerformed(ActionEvent event)
    {
        try
        {
            perform(event);
        }
        catch (Exception ex)
        {
            String message = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            MainFrame.getInstance().showError(message);
        }
    }
}