package com.pankajmahato.designpatterns.memento;

public class Runner {

    public static void main(String[] args) {

        TextEditor textEditor = new TextEditor();
        HistoryCaretaker historyCaretaker = new HistoryCaretaker();

        textEditor.writeContent("Draft version 1");
        historyCaretaker.push(textEditor.saveMemento());

        textEditor.writeContent(" + Draft version 2");
        historyCaretaker.push(textEditor.saveMemento());

        textEditor.writeContent(" + Draft version 3");

        System.out.println("Current state: " + textEditor.getContent());

        textEditor.restoreMemento(historyCaretaker.pop());
        System.out.println("After 1st Undo: " + textEditor.getContent());

        textEditor.restoreMemento(historyCaretaker.pop());
        System.out.println("After 2nd Undo: " + textEditor.getContent());
    }
}
