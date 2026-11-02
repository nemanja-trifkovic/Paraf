package rs.raf.controller;

import lombok.Getter;

@Getter
public final class ActionManager
{
    private final NewDocumentAction newDocumentAction = new NewDocumentAction();
    private final NewCodeDocumentAction newCodeDocumentAction = new NewCodeDocumentAction();
    private final NewFolderAction newFolderAction = new NewFolderAction();
    private final ExitAction exitAction = new ExitAction();

    private final OpenDocumentAction openDocumentAction= new OpenDocumentAction();
}