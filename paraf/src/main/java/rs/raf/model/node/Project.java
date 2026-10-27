package rs.raf.model.node;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import rs.raf.model.naming.NamingStrategy;
import rs.raf.model.naming.SequentialNamingStrategy;

@Getter
public final class Project
{
    private static final String ROOT_NAME = "Project";

    private final Folder root = new Folder(ROOT_NAME);
    @Getter(AccessLevel.NONE)
    private final NamingStrategy namingStrategy;

    public Project()
    {
        this(new SequentialNamingStrategy());
    }

    public Project(@NonNull NamingStrategy namingStrategy)
    {
        this.namingStrategy = namingStrategy;
    }

    public String nextDefaultName(String prefix)
    {
        return namingStrategy.nextName(prefix);
    }
}
