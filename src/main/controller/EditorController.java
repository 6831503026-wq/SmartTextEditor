package main.controller;

import main.service.TextEditorService;
import main.util.InputUtil;

public class EditorController {
    private final TextEditorService service = new TextEditorService();

    public void start() {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = InputUtil.readInt("Enter choice: ");

            switch (choice) {
                case 1 -> service.append();
                case 2 -> service.insert();
                case 3 -> service.delete();
                case 4 -> service.replace();
                case 5 -> service.undo();
                case 6 -> service.redo();
                case 7 -> service.display();
                case 8 -> service.search();
                case 9 -> service.statistics();
                case 10 -> service.showHistory();
                case 11 -> service.showCommandQueue();
                case 12 -> service.processNextCommand();
                case 13 -> service.goPreviousVersion();
                case 14 -> service.goNextVersion();
                case 15 -> service.autoLoopVersionPreview();
                case 16 -> service.saveToFile();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void showMenu() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║          ✨ SMART TEXT EDITOR ✨             ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║  1. Append Text                              ║");
        System.out.println("║  2. Insert Text                              ║");
        System.out.println("║  3. Delete Text                              ║");
        System.out.println("║  4. Replace Text                             ║");
        System.out.println("║  5. Undo                         [Stack]     ║");
        System.out.println("║  6. Redo                         [Stack]     ║");
        System.out.println("║  7. Display Text                             ║");
        System.out.println("║  8. Search Keyword               [Recursive] ║");
        System.out.println("║  9. Statistics                   [Iterative] ║");
        System.out.println("║ 10. Version History              [SLL]       ║");
        System.out.println("╠══════════════ ADVANCED Editor ═══════════════╣");
        System.out.println("║ 11. Show Command Queue           [Queue]     ║");
        System.out.println("║ 12. Process Next Command         [Queue]     ║");
        System.out.println("║ 13. Go to Previous Version       [DLL]       ║");
        System.out.println("║ 14. Go to Next Version           [DLL]       ║");
        System.out.println("║ 15. Auto Loop Version Preview    [CLL]       ║");
        System.out.println("║ 16. Save Text to File                        ║");
        System.out.println("║  0. Exit                                     ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
