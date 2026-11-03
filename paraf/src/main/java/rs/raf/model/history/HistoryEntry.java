package rs.raf.model.history;

import lombok.NonNull;

import java.time.LocalTime;

public record HistoryEntry(@NonNull LocalTime time, @NonNull String message)
{
}
