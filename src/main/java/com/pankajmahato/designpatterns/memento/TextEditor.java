package com.pankajmahato.designpatterns.memento;

public class TextEditor {

    private String content = "";

    public void writeContent(String content) {
        this.content += content;
    }

    public String getContent() {
        return content;
    }

    public EditorMemento saveMemento() {
        return new EditorMemento(content);
    }

    public void restoreMemento(EditorMemento memento) {
        if (memento != null) {
            this.content = memento.getContent();
        }
    }
}
