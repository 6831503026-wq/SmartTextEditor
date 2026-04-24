package main.service;

import main.dsa.StackManager;
import main.dsa.Queue;
import main.dsa.DoublyLinkedList;
import main.dsa.CircularLinkedList;
import main.data.VersionHistory;
import main.util.InputUtil;
import main.dsa.RecursiveSearch;
import java.io.FileWriter;
import java.io.IOException;

public class TextEditorService {

    private StringBuilder text = new StringBuilder();
    private StackManager stack = new StackManager();
    private VersionHistory history = new VersionHistory();
    private Queue<String> commandQueue = new Queue<>();
    private DoublyLinkedList<String> versionList = new DoublyLinkedList<>();
    private CircularLinkedList<String> circularVersions = new CircularLinkedList<>();
    private int currentVersionIndex = 0;

    public void append() {
        String input = InputUtil.readLine("Enter text: ");
        stack.save(text.toString());
        text.append(input);
        history.add("Append", text.toString());
        commandQueue.enqueue("Append: " + input);
        versionList.insert(text.toString());
        circularVersions.insert(text.toString());
    }

    private void showIndexedText() {
        if (text.length() == 0) {
            System.out.println("[Empty document]");
            return;
        }

        System.out.println("Text with index positions:");

        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i) + "(" + i + ") ");
        }

        System.out.println();
    }

    public void insert() {
        if (text.length() == 0) {
            System.out.println("Document is empty. Use position 0.");
        } else {
            showIndexedText(); // 👈 show index here
            System.out.println("Insert position range: 0 to " + text.length());
        }

        int pos = InputUtil.readInt("Position: ");

        if (pos < 0 || pos > text.length()) {
            System.out.println("Invalid position.");
            return;
        }

        String input = InputUtil.readLine("Text to insert: ");

        stack.save(text.toString());
        text.insert(pos, input);

        history.add("Insert", text.toString());
        commandQueue.enqueue("Insert at " + pos + ": " + input);
        versionList.insert(text.toString());
        circularVersions.insert(text.toString());

        System.out.println("Inserted successfully.");
    }

    public void delete() {
        int start = InputUtil.readInt("Start: ");
        int end = InputUtil.readInt("End: ");
        stack.save(text.toString());
        text.delete(start, end);
        history.add("Delete", text.toString());
        commandQueue.enqueue("Delete from " + start + " to " + end);
        versionList.insert(text.toString());
        circularVersions.insert(text.toString());
    }

    public void replace() {
        String target = InputUtil.readLine("Find: ");
        String rep = InputUtil.readLine("Replace: ");
        stack.save(text.toString());
        text = new StringBuilder(text.toString().replace(target, rep));
        history.add("Replace", text.toString());
        commandQueue.enqueue("Replace '" + target + "' with '" + rep + "'");
        versionList.insert(text.toString());
        circularVersions.insert(text.toString());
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

    // Queue Operations
    public void showCommandQueue() {
        if (commandQueue.isEmpty()) {
            System.out.println("Command queue is empty");
        } else {
            commandQueue.display();
        }
    }

    public void processNextCommand() {
        if (commandQueue.isEmpty()) {
            System.out.println("No commands to process");
        } else {
            String command = commandQueue.dequeue();
            System.out.println("Processing command: " + command);
        }
    }

    // DoublyLinkedList Operations for Version Navigation
    public void goPreviousVersion() {
        if (currentVersionIndex > 0) {
            currentVersionIndex--;
            text = new StringBuilder(versionList.get(currentVersionIndex));
            System.out.println("Moved to previous version: " + text);
        } else {
            System.out.println("Already at first version");
        }
    }

    public void goNextVersion() {
        if (currentVersionIndex < versionList.size() - 1) {
            currentVersionIndex++;
            text = new StringBuilder(versionList.get(currentVersionIndex));
            System.out.println("Moved to next version: " + text);
        } else {
            System.out.println("Already at latest version");
        }
    }

    // CircularLinkedList Operations
    public void autoLoopVersionPreview() {
        if (circularVersions.isEmpty()) {
            System.out.println("No versions available");
        } else {
            System.out.println("Circular version preview:");
            circularVersions.display();
        }
    }

    // Save to File
    public void saveToFile() {
        String filename = InputUtil.readLine("Enter filename (without extension): ");
        try (FileWriter writer = new FileWriter(filename + ".txt")) {
            writer.write(text.toString());
            System.out.println("File saved successfully: " + filename + ".txt");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
