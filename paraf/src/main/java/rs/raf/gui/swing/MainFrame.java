package rs.raf.gui.swing;


import rs.raf.controller.ActionManager;
import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.history.HistoryPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class MainFrame extends JFrame
{
    public static final String TITLE = "Paraf";

    private static final String FILE_MENU_TITLE = "File";
    private static final int TEXT_MARGIN = 8;
    private static final int FONT_SIZE = 14;

    private final JTextArea textArea;

    private MainFrame()
    {
        setTitle(TITLE);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width / 2, screenSize.height / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setJMenuBar(createMenuBar());
        add(createToolBar(), BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, FONT_SIZE));
        textArea.setBorder(BorderFactory.createEmptyBorder(
                TEXT_MARGIN, TEXT_MARGIN, TEXT_MARGIN, TEXT_MARGIN
        ));

        add(new JScrollPane(textArea), BorderLayout.CENTER);
        HistoryPanel historyPanel = new HistoryPanel(ApplicationFramework.getInstance().getHistory());

        add(historyPanel, BorderLayout.EAST);
    }

    private static final class Holder
    {
        private static final MainFrame INSTANCE = new MainFrame();
    }

    public static MainFrame getInstance()
    {
        return Holder.INSTANCE;
    }

    public JTextArea getTextArea()
    {
        return textArea;
    }

    private JMenuBar createMenuBar()
    {
        ActionManager actionManager = ApplicationFramework.getInstance().getActionManager();

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu(FILE_MENU_TITLE);
        fileMenu.setMnemonic(KeyEvent.VK_F);

        fileMenu.add(new JMenuItem(actionManager.getNewDocumentAction()));
        fileMenu.add(new JMenuItem(actionManager.getNewCodeDocumentAction()));
        fileMenu.add(new JMenuItem(actionManager.getNewFolderAction()));
        fileMenu.add(new JMenuItem(actionManager.getExitAction()));

        menuBar.add(fileMenu);
        return menuBar;
    }

    private JToolBar createToolBar()
    {
        ActionManager actionManager = ApplicationFramework.getInstance().getActionManager();

        JToolBar toolBar = new JToolBar();

        toolBar.add(actionManager.getNewDocumentAction());
        toolBar.add(actionManager.getNewCodeDocumentAction());
        toolBar.add(actionManager.getNewFolderAction());
        toolBar.add(actionManager.getExitAction());

        toolBar.setFloatable(false);
        return toolBar;
    }
}