package rs.raf.model.node;

import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

public class Folder extends NodeComponent
{
    public static final String BASE_NAME = "Folder";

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

    @Override
    public Folder getTargetFolder()
    {
        return this;
    }

    @Override
    public String getIconKey()
    {
        return "folder";
    }

    @Override
    public Document asDocument()
    {
        return null;
    }

    void addChild(@NonNull NodeComponent child)
    {
        children.add(child);
        child.setParent(this);
    }
}