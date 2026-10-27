package rs.raf.model.node;

import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

public class Folder extends NodeComponent
{
    public static final String DEFAULT_NAME_PREFIX = "Folder";

    private final List<NodeComponent> children = new ArrayList<>();

    public Folder(@NonNull String name)
    {
        super(name);
    }

    @Override
    public boolean isLeaf()
    {
        return false;
    }

    @Override
    public List<NodeComponent> getChildren()
    {
        return List.copyOf(children);
    }

    public void addChild(@NonNull NodeComponent child)
    {
        children.add(child);
        child.setParent(this);
    }
}