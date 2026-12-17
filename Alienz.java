import java.util.*;

public class Alienz {

    public static String alienOrder(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> indeg = new HashMap<>();

        for (String w : words) {
            for (char c : w.toCharArray()) {
                indeg.putIfAbsent(c, 0);
                adj.putIfAbsent(c, new HashSet<>());
            }
        }

        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i], w2 = words[i + 1];

            if (w1.length() > w2.length() && w1.startsWith(w2)) {
                return "";
            }

            int len = Math.min(w1.length(), w2.length());
            for (int j = 0; j < len; j++) {
                char a = w1.charAt(j), b = w2.charAt(j);
                if (a != b) {
                    if (adj.get(a).add(b)) {
                        indeg.put(b, indeg.get(b) + 1);
                    }
                    break;
                }
            }
        }

        Queue<Character> queue = new LinkedList<>();
        for (char c : indeg.keySet()) {
            if (indeg.get(c) == 0) queue.add(c);
        }

        StringBuilder result = new StringBuilder();
        while (!queue.isEmpty()) {
            char c = queue.poll();
            result.append(c);
            for (char next : adj.get(c)) {
                indeg.put(next, indeg.get(next) - 1);
                if (indeg.get(next) == 0) queue.add(next);
            }
        }

        return result.length() == indeg.size() ? result.toString() : "";
    }

    public static void main(String[] args) {
        String[] words = {"wrt", "wrf", "er", "ett", "rftt"};
        System.out.println(alienOrder(words));
    }
}