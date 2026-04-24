package main.service;

import main.dsa.StackManager;
import main.data.VersionHistory;
import main.util.InputUtil;
import main.dsa.RecursiveSearch;

public class TextEditorService {

    private StringBuilder text = new StringBuilder();
    private StackManager stack = new StackManager();
    private VersionHistory history = new VersionHistory();

    public void append() {
        String input = InputUtil.readLine("Enter text: ");
        stack.save(text.toString());
        text.append(input);
        history.add("Append", text.toString());
    }

    public void insert() {
        int pos = InputUtil.readInt("Position: ");
        String input = InputUtil.readLine("Text: ");
        stack.save(text.toString());
        text.insert(pos, input);
        history.add("Insert", text.toString());
    }

    public void delete() {
        int start = InputUtil.readInt("Start: ");
        int end = InputUtil.readInt("End: ");
        stack.save(text.toString());
        text.delete(start, end);
        history.add("Delete", text.toString());
    }

    public void replace() {
        String target = InputUtil.readLine("Find: ");
        String rep = InputUtil.readLine("Replace: ");
        stack.save(text.toString());
        text = new StringBuilder(text.toString().replace(target, rep));
        history.add("Replace", text.toString());
    }

    public void undo() {
        text = new StringBuilder(stack.undo(text.toString()));
    }

    public void redo() {
        text = new StringBuilder(stack.redo(text.toString()));
    }

    public void display() {
        System.out.println("TEXT: " + text);
    }

    public void search() {
        String key = InputUtil.readLine("Keyword: ");
        int count = RecursiveSearch.count(text.toString(), key, 0);
        System.out.println("Found: " + count);
    }

    public void statistics() {
        System.out.println("Chars: " + text.length());
    }

    public void showHistory() {
        history.show();
    }
}
