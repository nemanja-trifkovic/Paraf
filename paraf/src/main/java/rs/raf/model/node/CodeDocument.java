package rs.raf.model.node;

import lombok.NonNull;

public class CodeDocument extends Document
{
    public static final String BASE_NAME = "Code";

    public CodeDocument(@NonNull String name)
    {
        super(name);
    }

    @Override
    public boolean isMonospaced()
    {
        return true;
    }

    @Override
    public boolean isLineWrap()
    {
        return false;
    }

    @Override
    public String getIconKey()
    {
        return "code";
    }
}