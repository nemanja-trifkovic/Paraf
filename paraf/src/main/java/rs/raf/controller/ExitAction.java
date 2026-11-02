package rs.raf.controller;

import rs.raf.gui.swing.MainFrame;

import java.awt.event.ActionEvent;

public class ExitAction extends ParafAbstractAction
{
    public ExitAction()
    {
        super("Exit", "Exiting the application");
    }

    @Override
    protected void perform(ActionEvent event)
    {
        MainFrame.getInstance().close();
        System.exit(0);
    }
}