package rs.raf.model.node;

import lombok.NonNull;

import java.util.List;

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

    @Override
    public String getIconKey()
    {
        return isMonospaced() ? "code" : "plain";
    }

    @Override
    public Document asDocument()
    {
        return this;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(@NonNull String content)
    {
        this.content = content;
    }
}