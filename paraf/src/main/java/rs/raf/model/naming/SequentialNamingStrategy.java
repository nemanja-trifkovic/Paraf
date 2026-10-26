package rs.raf.model.naming;

import java.util.HashMap;
import java.util.Map;

public final class SequentialNamingStrategy implements NamingStrategy
{
    private final Map<String, Integer> counters = new HashMap<>();

    @Override
    public String nextName(String baseName)
    {
        int current = counters.getOrDefault(baseName, 0);
        int next = current + 1;
        counters.put(baseName, next);

        return baseName + next;
    }
}
