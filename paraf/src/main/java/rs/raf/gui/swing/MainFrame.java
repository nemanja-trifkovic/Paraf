package rs.raf.gui.swing;


import rs.raf.controller.ActionManager;
import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.history.HistoryPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public final class MainFrame
{
    public static final String TITLE = "Paraf";

    private static final int TEXT_MARGIN = 8;
    private static final int FONT_SIZE = 14;

    private final JFrame frame;
    private final JTextArea textArea;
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

        this.textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, FONT_SIZE));
        textArea.setBorder(BorderFactory.createEmptyBorder(TEXT_MARGIN, TEXT_MARGIN, TEXT_MARGIN, TEXT_MARGIN));

        this.historyPanel = new HistoryPanel(app.getHistory());

        frame.setJMenuBar(new MainMenuBar(actions));
        frame.add(new MainToolBar(actions), BorderLayout.NORTH);
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);
        frame.add(historyPanel,BorderLayout.EAST);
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
