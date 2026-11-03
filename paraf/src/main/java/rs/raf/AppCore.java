package rs.raf;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.ParafTheme;

import static javax.swing.SwingUtilities.invokeLater;

public class AppCore {

    public static void main(String[] args)
    {
        invokeLater(() ->
        {
            ParafTheme.install();
            ApplicationFramework.getInstance().initialize();
        });
    }
}
