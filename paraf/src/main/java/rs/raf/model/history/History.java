package rs.raf.model.history;

import lombok.NonNull;
import rs.raf.model.AbstractPublisher;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class History extends AbstractPublisher
{
    private final List<HistoryEntry> entries = new ArrayList<>();

    public void addEntry(@NonNull String message)
    {
        entries.add(new HistoryEntry(LocalTime.now(),message));
        notifySubscribers();
    }

    public List<HistoryEntry> getEntries()
    {
        return Collections.unmodifiableList(entries);
    }
}
