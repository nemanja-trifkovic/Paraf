package rs.raf.model.node;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import rs.raf.model.AbstractPublisher;
import rs.raf.model.naming.NamingStrategy;

@Getter
public final class NodeManager extends AbstractPublisher
{
    private static final String ROOT_NAME = "Project";

    private final Folder root = new Folder(ROOT_NAME);
    @Getter(AccessLevel.NONE)
    private final NamingStrategy namingStrategy;

    public NodeManager(@NonNull NamingStrategy namingStrategy)
    {
        this.namingStrategy = namingStrategy;
    }

    public String nextDefaultName(String baseName)
    {
        return namingStrategy.nextName(baseName);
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

    public Folder resolveTargetFolder(NodeComponent selected)
    {
        if(selected == null)
            return root;

        Folder target = selected.getTargetFolder();
        return target != null ? target : root;
    }
}
