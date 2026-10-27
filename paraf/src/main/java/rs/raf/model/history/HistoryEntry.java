package rs.raf.model.history;

import lombok.NonNull;
import lombok.Value;

import java.time.LocalTime;

@Value
public class HistoryEntry
{
    @NonNull
    LocalTime time;
    @NonNull
    String message;
}
