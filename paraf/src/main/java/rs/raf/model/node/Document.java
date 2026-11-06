package rs.raf.model.node;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public abstract class Document extends NodeLeaf
{
    @NonNull
    private String content = "";

    protected Document(@NonNull String name)
    {
        super(name);
    }

    public abstract boolean isMonospaced();
    public abstract boolean isLineWrap();
}
