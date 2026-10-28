package rs.raf.controller;

import lombok.Getter;

@Getter
public final class ActionManager
{
    private final NewFolderAction newFolderAction = new NewFolderAction();
    private final ExitAction exitAction = new ExitAction();
}
