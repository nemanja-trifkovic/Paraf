package rs.raf.model.node;

import lombok.NonNull;

public abstract class Document extends NodeComponent
{
    private String content  = "";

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

    public String getContent()
    {
        return content;
    }

    public void setContent(@NonNull String content)
    {
        this.content = content;
    }
}