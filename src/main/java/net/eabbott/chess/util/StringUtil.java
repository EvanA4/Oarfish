package net.eabbott.chess.util;

import java.util.Vector;

public class StringUtil {
    public static String[] words(String src) {
        String[] split = src.split(" ");
        Vector<String> words = new Vector<>();
        for (String candidate : split) {
            if (!candidate.isEmpty()) {
                words.add(candidate);
            }
        }
        return words.toArray(new String[0]);
    }
}
