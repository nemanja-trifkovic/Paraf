package rs.raf.model.node;

import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

public abstract class NodeComposite extends NodeComponent
{
    private final List<NodeComponent> children = new ArrayList<>();

    protected NodeComposite(@NonNull String name)
    {
        super(name);
    }

    @Override
    public final boolean isLeaf()
    {
        return false;
    }

    @Override
    public final List<NodeComponent> getChildren()
    {
        return List.copyOf(children);
    }

    @Override
    public final NodeComposite getTargetComposite()
    {
        return this;
    }

    void addChild(@NonNull NodeComponent child)
    {
        if (child.getParent() != null)
        {
            throw new IllegalArgumentException("Node already has a parent");
        }

        children.add(child);
        child.setParent(this);
    }
}
