package rs.raf.model.node;

import lombok.NonNull;

import java.util.List;

public abstract class NodeLeaf extends NodeComponent
{
    protected NodeLeaf(@NonNull String name)
    {
        super(name);
    }

    @Override
    public final boolean isLeaf()
    {
        return true;
    }

    @Override
    public final List<NodeComponent> getChildren()
    {
        return List.of();
    }

    @Override
    public final NodeComposite getTargetComposite()
    {
        return getParent();
    }
}
