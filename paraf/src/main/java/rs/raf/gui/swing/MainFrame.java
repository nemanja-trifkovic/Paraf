package rs.raf.gui.swing;

import lombok.Getter;
import rs.raf.controller.ActionManager;
import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.editor.EditorPanel;
import rs.raf.gui.swing.history.HistoryPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

@Getter
public final class MainFrame
{
    public static final String TITLE = "Paraf";

    private final JFrame frame;
    private final EditorPanel editorPanel;
    private final HistoryPanel historyPanel;

    private MainFrame()
    {
        ApplicationFramework app = ApplicationFramework.getInstance();
        ActionManager actions = app.getActionManager();

        this.frame =new JFrame(TITLE);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setSize(screenSize.width / 2, screenSize.height / 2);
        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                actions.getExitAction().actionPerformed(new ActionEvent(frame,ActionEvent.ACTION_PERFORMED,"close"));
            }
        });

        this.editorPanel = new EditorPanel();
        this.historyPanel = new HistoryPanel(app.getHistory());

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, editorPanel, historyPanel);
        splitPane.setResizeWeight(0.9);
        splitPane.setDividerLocation(0.9);
        splitPane.setContinuousLayout(true);

        frame.setJMenuBar(new MainMenuBar(actions));
        frame.add(new MainToolBar(actions), BorderLayout.NORTH);
        frame.add(splitPane, BorderLayout.CENTER);
    }

    private static final class Holder
    {
        private static final MainFrame INSTANCE = new MainFrame();
    }

    public static MainFrame getInstance()
    {
        return Holder.INSTANCE;
    }

    public void display()
    {
        frame.setVisible(true);
    }

    public void close()
    {
        frame.dispose();
    }

    public void showError(String message)
    {
        JOptionPane.showMessageDialog(frame, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
