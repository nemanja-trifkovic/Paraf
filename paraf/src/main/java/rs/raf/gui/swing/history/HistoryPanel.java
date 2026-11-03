package rs.raf.gui.swing.history;

import lombok.NonNull;
import rs.raf.gui.swing.ParafTheme;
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

    private final History history;
    private final JTextArea textArea = new JTextArea();

    public HistoryPanel(@NonNull History history)
    {
        this.history = history;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(ParafTheme.HISTORY_BORDER));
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
        header.setBackground(ParafTheme.PRIMARY);
        header.setBorder(new EmptyBorder(10, 12, 10, 12));

        JLabel title = new JLabel("History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(ParafTheme.TEXT_INVERSE);

        header.add(title, BorderLayout.CENTER);

        return header;
    }

    private JScrollPane createHistoryArea()
    {
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textArea.setForeground(ParafTheme.HISTORY_TEXT);
        textArea.setBackground(ParafTheme.HISTORY_BACKGROUND);
        textArea.setSelectionColor(ParafTheme.HISTORY_HEADER);
        textArea.setSelectedTextColor(ParafTheme.TEXT_INVERSE);
        textArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, ParafTheme.HISTORY_BORDER));
        scrollPane.getViewport().setBackground(ParafTheme.HISTORY_BACKGROUND);

        return scrollPane;
    }
}
