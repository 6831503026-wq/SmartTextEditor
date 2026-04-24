package main.dsa;

import java.util.Stack;

public class StackManager {
    private Stack<String> undo = new Stack<>();
    private Stack<String> redo = new Stack<>();

    public void save(String text) {
        undo.push(text);
        redo.clear();
    }

    public String undo(String current) {
        if (undo.isEmpty()) return current;
        redo.push(current);
        return undo.pop();
    }

    public String redo(String current) {
        if (redo.isEmpty()) return current;
        undo.push(current);
        return redo.pop();
    }
}
