

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        int vowelCount = 0;
        int consonantCount = 0;
        int charsWithoutSpaces = 0;
        int wordCount = 0;
        int sentenceCount = 0;

        StringBuilder currentWord = new StringBuilder();
        String longestWord = "";

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String text = scanner.nextLine();

        int totalChars = text.length();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                currentWord.append(c);
                charsWithoutSpaces++;

                if (Character.isLetter(c)) {
                    if (isVowel(c)) {
                        vowelCount++;
                    } else {
                        consonantCount++;
                    }
                }

            } else {

                if (c == '.' || c == '!' || c == '?') {
                    sentenceCount++;
                }

                if (currentWord.length() > 0) {
                    wordCount++;
                    String word = currentWord.toString();
                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }
                    currentWord.setLength(0); // reset for next word
                }

                if (c != ' ') {
                    charsWithoutSpaces++;
                }
            }
        }

        // handle the last word (if any) after loop ends
        if (currentWord.length() > 0) {
            wordCount++;
            String word = currentWord.toString();
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        System.out.println("Total characters with spaces: " + totalChars);
        System.out.println("Total characters without spaces: " + charsWithoutSpaces);
        System.out.println("Total vowels: " + vowelCount);
        System.out.println("Total consonants: " + consonantCount);
        System.out.println("Total words: " + wordCount);
        System.out.println("Total sentences: " + sentenceCount);
        System.out.println("Longest word: " + longestWord);
    }

    public static boolean isVowel(char c) {
        c = Character.toLowerCase(c);
        return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
    }
}
