package rs.raf.gui.swing;

import lombok.AccessLevel;
import lombok.Getter;
import rs.raf.controller.ActionManager;
import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.editor.EditorPanel;
import rs.raf.gui.swing.history.HistoryPanel;
import rs.raf.gui.swing.tree.view.DocumentTreePanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@Getter
public final class MainFrame
{
    public static final String TITLE = "Paraf";

    private static final double FRAME_WIDTH_RATIO = 0.7;
    private static final double FRAME_HEIGHT_RATIO = 0.7;
    private static final int MIN_FRAME_WIDTH = 1000;
    private static final int MIN_FRAME_HEIGHT = 600;

    private static final double TREE_WIDTH_RATIO = 0.15;
    private static final int TREE_MIN_WIDTH = 200;
    private static final int TREE_MAX_WIDTH = 290;

    @Getter(AccessLevel.NONE)
    private final JFrame frame;
    private final ActionManager actionManager;
    private final EditorPanel editorPanel;
    private final HistoryPanel historyPanel;
    private final DocumentTreePanel treePanel;

    private MainFrame()
    {
        ApplicationFramework app = ApplicationFramework.getInstance();

        this.frame =new JFrame(TITLE);
        configureFrame();

        this.actionManager = new ActionManager();
        this.editorPanel = new EditorPanel();
        this.historyPanel = new HistoryPanel(app.getHistory());
        this.treePanel = new DocumentTreePanel(app.getNodeManager());

        this.treePanel.setDoubleClickAction(actionManager.getOpenDocumentAction());

        frame.setJMenuBar(new MainMenuBar(actionManager));
        frame.add(new MainToolBar(actionManager), BorderLayout.NORTH);
        frame.add(buildContent(), BorderLayout.CENTER);
    }

    private void configureFrame()
    {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screenSize.width * FRAME_WIDTH_RATIO);
        int height = (int) (screenSize.height * FRAME_HEIGHT_RATIO);

        frame.setMinimumSize(new Dimension(MIN_FRAME_WIDTH,MIN_FRAME_HEIGHT));
        frame.setSize(width,height);
        frame.setLocationRelativeTo(null);

        try
        {
            Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/images/app-icon.png"));
            frame.setIconImage(icon);
        }
        catch (Exception e)
        {
            System.err.println("App icon not found");
        }

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                actionManager.getExitAction().actionPerformed(new ActionEvent(frame,ActionEvent.ACTION_PERFORMED,"close"));
            }
        });
    }

    private JComponent buildContent()
    {
        JSplitPane treeEditorSplit = buildTreeEditorSplit();
        return buildContentHistorySplit(treeEditorSplit);
    }

    private JSplitPane buildTreeEditorSplit()
    {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,treePanel,editorPanel);
        split.setResizeWeight(0.0);
        split.setDividerLocation(computeTreeWidth());
        split.setContinuousLayout(true);
        split.setDividerSize(6);
        split.setBorder(null);
        return split;
    }

    private JSplitPane buildContentHistorySplit(Component content)
    {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, content, historyPanel);
        split.setResizeWeight(0.75);
        split.setContinuousLayout(true);
        split.setDividerSize(6);
        split.setBorder(null);

        split.addComponentListener(new ComponentAdapter()
        {
            @Override
            public void componentResized(ComponentEvent e)
            {
                split.setDividerLocation(0.75);
            }
        });

        return split;
    }

    private int computeTreeWidth()
    {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int scaled = (int) (screenSize.width * TREE_WIDTH_RATIO);
        return Math.max(TREE_MIN_WIDTH, Math.min(TREE_MAX_WIDTH, scaled));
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
