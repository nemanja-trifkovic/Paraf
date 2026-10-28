package rs.raf.core;


import lombok.Getter;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.history.History;
import rs.raf.model.naming.SequentialNamingStrategy;
import rs.raf.model.node.Project;

@Getter
public final class ApplicationFramework
{
    private final Project project;
    private final History history;

    private ApplicationFramework()
    {
        this.project = new Project(new SequentialNamingStrategy());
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
        MainFrame.getInstance().setVisible(true);
    }
}
