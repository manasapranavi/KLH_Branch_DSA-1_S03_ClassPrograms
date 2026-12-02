import java.util.*;

/*
 * TypeRight (simple version): Spell Checker + Autocomplete
 *
 * Data structures used:
 *   1. Trie     -> for autocomplete (find words that start with a prefix)
 *   2. HashSet  -> to quickly check if a word is spelled correctly
 *   3. 2D array -> Dynamic Programming for edit distance (spelling suggestions)
 */
public class TypeRightSimple {

    // ---------- Trie ----------
    // Each node has 26 children (a to z) and a flag saying "a word ends here"
    static class Node {
        Node[] child = new Node[26];
        boolean isWord = false;
    }

    static Node root = new Node();
    static HashSet<String> words = new HashSet<>();

    // Add a word to both the HashSet and the Trie
    static void addWord(String w) {
        words.add(w);
        Node cur = root;
        for (char c : w.toCharArray()) {
            int i = c - 'a';                    // 'a' -> 0, 'b' -> 1, ...
            if (cur.child[i] == null) {
                cur.child[i] = new Node();      // create the path if missing
            }
            cur = cur.child[i];
        }
        cur.isWord = true;                      // mark the end of the word
    }

    // Go through every word below this node and collect it
    static void collect(Node node, String current, ArrayList<String> result) {
        if (node.isWord) {
            result.add(current);
        }
        for (int i = 0; i < 26; i++) {
            if (node.child[i] != null) {
                collect(node.child[i], current + (char) ('a' + i), result);
            }
        }
    }

    // ---------- Feature 1: Autocomplete ----------
    static void autocomplete(String prefix) {
        Node cur = root;
        // Walk down the Trie following the letters of the prefix
        for (char c : prefix.toCharArray()) {
            int i = c - 'a';
            if (cur.child[i] == null) {
                System.out.println("No suggestions found.");
                return;
            }
            cur = cur.child[i];
        }
        // Collect every word that starts with this prefix
        ArrayList<String> result = new ArrayList<>();
        collect(cur, prefix, result);

        System.out.println("Suggestions:");
        int count = 0;
        for (String w : result) {
            System.out.println("  " + w);
            count++;
            if (count == 5) break;              // show at most 5
        }
    }

    // ---------- Edit distance (Dynamic Programming) ----------
    // Number of changes (insert, delete, replace) needed to turn word a into word b
    static int editDistance(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];

        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;   // delete all letters
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;   // insert all letters

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                int delete = dp[i - 1][j] + 1;
                int insert = dp[i][j - 1] + 1;
                int replace = dp[i - 1][j - 1] + cost;
                dp[i][j] = Math.min(delete, Math.min(insert, replace));
            }
        }
        return dp[a.length()][b.length()];
    }

    // ---------- Feature 2: Spell check ----------
    static void spellCheck(String word) {
        if (words.contains(word)) {
            System.out.println("\"" + word + "\" is spelled correctly.");
            return;
        }

        // Not found: look for the closest dictionary word
        String best = "";
        int bestDistance = 999;
        for (String w : words) {
            int d = editDistance(word, w);
            if (d < bestDistance) {
                bestDistance = d;
                best = w;
            }
        }

        if (bestDistance <= 2) {
            System.out.println("Not found. Did you mean: " + best + " ?");
        } else {
            System.out.println("Not found. No close suggestion.");
        }
    }

    // Only lowercase letters a-z are allowed
    static boolean isValid(String s) {
        return s.matches("[a-z]+");
    }

    // ---------- Main menu ----------
    public static void main(String[] args) {
        String[] starter = {
            "program", "programming", "project", "problem", "process", "processor",
            "python", "java", "data", "structure", "algorithm", "array", "tree",
            "trie", "graph", "stack", "queue", "heap", "hash", "search", "sort",
            "string", "spell", "spelling", "checker", "complete", "autocomplete",
            "computer", "college", "student", "teacher", "exam", "engineering",
            "design", "database", "network", "memory"
        };
        for (String w : starter) {
            addWord(w);
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("=== TypeRight: Spell Checker and Autocomplete ===");

        while (true) {
            System.out.println();
            System.out.println("1. Autocomplete");
            System.out.println("2. Spell check");
            System.out.println("3. Add a word");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Enter prefix: ");
                String p = sc.nextLine().trim().toLowerCase();
                if (isValid(p)) autocomplete(p);
                else System.out.println("Use letters a-z only.");

            } else if (choice.equals("2")) {
                System.out.print("Enter word: ");
                String w = sc.nextLine().trim().toLowerCase();
                if (isValid(w)) spellCheck(w);
                else System.out.println("Use letters a-z only.");

            } else if (choice.equals("3")) {
                System.out.print("New word: ");
                String w = sc.nextLine().trim().toLowerCase();
                if (isValid(w)) {
                    addWord(w);
                    System.out.println("Word added.");
                } else {
                    System.out.println("Use letters a-z only.");
                }

            } else if (choice.equals("4")) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}