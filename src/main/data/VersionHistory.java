package main.data;

import main.model.VersionNode;

public class VersionHistory {
    private VersionNode head;

    public void add(String action, String text) {
        VersionNode node = new VersionNode(action, text);

        if (head == null) {
            head = node;
        } else {
            VersionNode temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = node;
        }
    }

    public void show() {
        VersionNode temp = head;
        while (temp != null) {
            System.out.println(temp.action + " -> " + temp.text);
            temp = temp.next;
        }
    }
}
