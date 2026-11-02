package rs.raf.model.node;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.List;

@Getter
public abstract class NodeComponent
{
    private final String name;
    @Setter(AccessLevel.PACKAGE)
    private Folder parent;

    public NodeComponent(@NonNull String name)
    {
        this.name = name;
    }

    public abstract boolean isLeaf();
    public abstract List<NodeComponent> getChildren();
    public abstract Folder getTargetFolder();
    public abstract String getIconKey();
    public abstract Document asDocument();
}
