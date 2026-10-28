package rs.raf.gui.swing.history;

import lombok.NonNull;
import rs.raf.model.Subscriber;
import rs.raf.model.history.History;
import rs.raf.model.history.HistoryEntry;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public final class HistoryPanel extends JPanel implements Subscriber
{
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final Color HEADER_COLOR = new Color(42, 112, 213);
    private static final Color BORDER_COLOR = new Color(89, 142, 205);
    private static final Color PANEL_COLOR = new Color(232, 242, 255);
    private static final Color CONTENT_COLOR = new Color(250, 252, 255);
    private static final Color TEXT_COLOR = new Color(30, 55, 90);

    private final History history;
    private final JTextArea textArea = new JTextArea();

    public HistoryPanel(@NonNull History history)
    {
        this.history = history;

        setLayout(new BorderLayout());
        setBackground(PANEL_COLOR);
        setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        setPreferredSize(new Dimension(260, 180));

        add(createHeader(), BorderLayout.NORTH);
        add(createHistoryArea(), BorderLayout.CENTER);

        history.addSubscriber(this);
        refresh();
    }

    @Override
    public void update()
    {
        if(SwingUtilities.isEventDispatchThread())
            refresh();
        else
            SwingUtilities.invokeLater(this::refresh);
    }

    private void refresh()
    {
        StringBuilder content = new StringBuilder();

        for (HistoryEntry entry : history.getEntries())
        {
            if(!content.isEmpty())
            {
                content.append(System.lineSeparator());
            }

            content.append("[")
                    .append(entry.getTime().format(TIME_FORMATTER))
                    .append("] ")
                    .append(entry.getMessage());
        }

        textArea.setText(content.toString());
    }

    private JPanel createHeader()
    {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_COLOR);
        header.setBorder(new EmptyBorder(10, 12, 10, 12));

        JLabel title = new JLabel("History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(Color.WHITE);

        header.add(title, BorderLayout.CENTER);

        return header;
    }

    private JScrollPane createHistoryArea()
    {
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textArea.setForeground(TEXT_COLOR);
        textArea.setBackground(CONTENT_COLOR);
        textArea.setSelectionColor(HEADER_COLOR);
        textArea.setSelectedTextColor(Color.WHITE);
        textArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));

        scrollPane.getViewport().setBackground(CONTENT_COLOR);

        return scrollPane;
    }
}
