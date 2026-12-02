import java.util.*;

public class TypeRight {

    static HashSet<String> dictionary = new HashSet<>();

    // Add words to dictionary
    static void addWords() {
        dictionary.add("apple");
        dictionary.add("application");
        dictionary.add("apply");
        dictionary.add("banana");
        dictionary.add("computer");
        dictionary.add("college");
        dictionary.add("coding");
        dictionary.add("java");
        dictionary.add("javascript");
        dictionary.add("student");
        dictionary.add("study");
        dictionary.add("school");
    }

    // Check spelling
    static void spellCheck(String word) {

        word = word.toLowerCase();

        if (dictionary.contains(word)) {
            System.out.println("Correct spelling!");
        } else {
            System.out.println("Word not found.");
            System.out.println("Try autocomplete to find a suggestion.");
        }
    }

    // Autocomplete
    static void autocomplete(String prefix) {

        prefix = prefix.toLowerCase();

        boolean found = false;

        System.out.println("\nAutocomplete Suggestions:");

        for (String word : dictionary) {

            if (word.startsWith(prefix)) {
                System.out.println(word);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No suggestions found.");
        }
    }

    // Display dictionary
    static void displayDictionary() {

        System.out.println("\nDictionary Words:");

        for (String word : dictionary) {
            System.out.println(word);
        }
    }

    // Search word
    static void searchWord(String word) {

        word = word.toLowerCase();

        if (dictionary.contains(word)) {
            System.out.println("Word found in dictionary.");
        } else {
            System.out.println("Word not found.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        addWords();

        int choice;

        do {

            System.out.println("\n========== TYPERIGHT ==========");
            System.out.println("1. Check Spelling");
            System.out.println("2. Autocomplete");
            System.out.println("3. Search Word");
            System.out.println("4. Display Dictionary");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter a word: ");
                    String word = sc.nextLine();

                    spellCheck(word);
                    break;

                case 2:
                    System.out.print("Enter starting letters: ");
                    String prefix = sc.nextLine();

                    autocomplete(prefix);
                    break;

                case 3:
                    System.out.print("Enter a word to search: ");
                    String search = sc.nextLine();

                    searchWord(search);
                    break;

                case 4:
                    displayDictionary();
                    break;

                case 5:
                    System.out.println("Thank you for using TypeRight!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}