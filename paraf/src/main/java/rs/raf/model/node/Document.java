package rs.raf.model.node;

import lombok.Getter;
import lombok.NonNull;

import java.util.List;

@Getter
public abstract class Document extends NodeComponent
{
    private String content = "";

    public Document(@NonNull String name)
    {
        super(name);
    }

    public abstract boolean isMonospaced();
    public abstract boolean isLineWrap();

    @Override
    public boolean isLeaf()
    {
        return true;
    }

    @Override
    public List<NodeComponent> getChildren()
    {
        return List.of();
    }

    @Override
    public Folder getTargetFolder()
    {
        return getParent();
    }

    public void setContent(@NonNull String content)
    {
        this.content = content;
    }
}