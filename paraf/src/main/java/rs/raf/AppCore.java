package rs.raf;

import rs.raf.core.ApplicationFramework;

import static javax.swing.SwingUtilities.invokeLater;

public class AppCore {

    public static void main(String[] args)
    {
        invokeLater(() -> ApplicationFramework.getInstance().initialize());
    }
}
