import java.util.*;

class Verifying_anAlienDictionary { // Leetcode 953
    public boolean isAlienSorted(String[] words, String order) {
        HashMap<Character, Integer> orderMap = new HashMap<>();

        for (int i = 0; i < order.length(); i++) {
            orderMap.put(order.charAt(i), i);
        }

        for (int i = 0; i < words.length - 1; i++) {
            if (!isSorted(words[i], words[i + 1], orderMap)) {
                return false;
            }
        }

        return true;
    }

    private boolean isSorted(String word1, String word2, HashMap<Character, Integer> orderMap) {
        int len1 = word1.length(), len2 = word2.length();
        int minLength = Math.min(len1, len2);

        for (int i = 0; i < minLength; i++) {
            char ch1 = word1.charAt(i);
            char ch2 = word2.charAt(i);
            
            if (ch1 != ch2) {
                return orderMap.get(ch1) < orderMap.get(ch2);
            }
        }
        return len1 <= len2;
    }
}