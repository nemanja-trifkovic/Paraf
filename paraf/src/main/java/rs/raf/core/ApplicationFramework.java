package rs.raf.core;


import lombok.Getter;
import rs.raf.gui.swing.MainFrame;
import rs.raf.gui.swing.ParafTheme;
import rs.raf.model.history.History;
import rs.raf.model.naming.SequentialNamingStrategy;
import rs.raf.model.node.NodeManager;

@Getter
public final class ApplicationFramework
{
    private final NodeManager nodeManager;
    private final History history;

    private ApplicationFramework()
    {
        this.nodeManager = new NodeManager(new SequentialNamingStrategy());
        this.history = new History();
    }

    private static final class Holder
    {
        private static final ApplicationFramework INSTANCE = new ApplicationFramework();
    }

    public static ApplicationFramework getInstance()
    {
        return Holder.INSTANCE;
    }

    public void initialize()
    {
        ParafTheme.install();
        MainFrame.getInstance().display();
    }
}
