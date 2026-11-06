package rs.raf.model.node;

import lombok.NonNull;

public class Folder extends NodeComposite
{
    public static final String BASE_NAME = "Folder";

    public Folder(@NonNull String name)
    {
        super(name);
    }

    @Override
    public String getIconKey()
    {
        return "folder";
    }
}