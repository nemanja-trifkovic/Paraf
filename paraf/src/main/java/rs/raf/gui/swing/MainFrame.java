package rs.raf.gui.swing;

import lombok.AccessLevel;
import lombok.Getter;
import rs.raf.controller.ActionManager;
import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.editor.EditorPanel;
import rs.raf.gui.swing.history.HistoryPanel;
import rs.raf.gui.swing.tree.DocumentTreePanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@Getter
public final class MainFrame
{
    public static final String TITLE = "Paraf";

    @Getter(AccessLevel.NONE)
    private final JFrame frame;
    private final EditorPanel editorPanel;
    private final HistoryPanel historyPanel;
    private final DocumentTreePanel treePanel;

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
        this.treePanel = new DocumentTreePanel(app.getProject());

        this.treePanel.setDoubleClickAction(actions.getOpenDocumentAction());

        JSplitPane treeEditorSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, treePanel, editorPanel);
        treeEditorSplit.setResizeWeight(0);
        treeEditorSplit.setDividerLocation(220);
        treeEditorSplit.setContinuousLayout(true);

        JSplitPane contentHistorySplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, treeEditorSplit, historyPanel);
        contentHistorySplit.setResizeWeight(0.75);
        contentHistorySplit.setContinuousLayout(true);

        contentHistorySplit.addComponentListener(new ComponentAdapter()
        {
            @Override
            public void componentResized(ComponentEvent e)
            {
                contentHistorySplit.setDividerLocation(0.75);
            }
        });

        frame.setJMenuBar(new MainMenuBar(actions));
        frame.add(new MainToolBar(actions), BorderLayout.NORTH);
        frame.add(contentHistorySplit, BorderLayout.CENTER);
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
