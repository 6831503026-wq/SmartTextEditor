package main.dsa;

public class RecursiveSearch {

    public static int count(String text, String key, int index) {
        int found = text.indexOf(key, index);
        if (found == -1) return 0;
        return 1 + count(text, key, found + key.length());
    }
}
