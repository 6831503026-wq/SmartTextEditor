package main.model;

public class VersionNode {
    public String action;
    public String text;
    public VersionNode next;

    public VersionNode(String action, String text) {
        this.action = action;
        this.text = text;
    }
}
