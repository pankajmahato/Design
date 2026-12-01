package com.pankajmahato.designpatterns.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistoryCaretaker {

    private final Deque<EditorMemento> history = new ArrayDeque<>();

    public void push(EditorMemento memento) {
        history.push(memento);
    }

    public EditorMemento pop() {
        return history.isEmpty() ? null : history.pop();
    }
}
