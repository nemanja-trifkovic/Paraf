package rs.raf.controller;

import javax.swing.*;
import java.awt.event.ActionEvent;

public abstract class ParafAbstractAction extends AbstractAction {

    public ParafAbstractAction(String name, String description) {
        putValue(NAME, name);
        putValue(SHORT_DESCRIPTION, description);
    }

    protected abstract void perform(ActionEvent event);

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            perform(e);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Message Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
