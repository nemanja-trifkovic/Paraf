package rs.raf.model.node;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import rs.raf.model.AbstractPublisher;
import rs.raf.model.naming.NamingStrategy;
import rs.raf.model.naming.SequentialNamingStrategy;

@Getter
public final class Project extends AbstractPublisher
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

    private void addNode(@NonNull Folder target, @NonNull NodeComponent node)
    {
        target.addChild(node);
        notifySubscribers();
    }

    public void addFolder(@NonNull Folder target, @NonNull Folder folder)
    {
        addNode(target, folder);
    }

    public void addDocument(@NonNull Folder target, @NonNull Document document)
    {
        addNode(target, document);
    }
}
