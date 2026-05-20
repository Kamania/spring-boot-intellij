package org.chiira;

public class LongestString {
    public static String find(String[] words) {

        if (words == null || words.length == 0) {
            return null;
        }

        String longest = words[0];

        for (String word : words) {
            if (word != null && word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }
}
