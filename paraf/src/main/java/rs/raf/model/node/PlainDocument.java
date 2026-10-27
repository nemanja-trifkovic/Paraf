package rs.raf.model.node;

import lombok.NonNull;

public class PlainDocument extends Document
{
    public static final String DEFAULT_NAME_PREFIX = "Document";

    public PlainDocument(@NonNull String name)
    {
        super(name);
    }

    @Override
    public boolean isMonospaced()
    {
        return false;
    }

    @Override
    public boolean isLineWrap()
    {
        return true;
    }
}
