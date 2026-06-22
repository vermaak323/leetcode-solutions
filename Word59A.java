import java.util.Scanner;

public class Word59A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String inputWord = sc.next();
        int upperCaseCharacters = 0, lowerCaseCharacters = 0;
        for (int i = 0; i < inputWord.length(); i++) {
            if (Character.isUpperCase(inputWord.charAt(i))) {
                upperCaseCharacters++;
            } else if (Character.isLowerCase(inputWord.charAt(i))) {
                lowerCaseCharacters++;
            }
        }
        if (upperCaseCharacters > lowerCaseCharacters) {
            System.out.println(inputWord.toUpperCase());
        } else if (upperCaseCharacters < lowerCaseCharacters) {
            System.out.println(inputWord.toLowerCase());
        } else {
            System.out.println(inputWord.toLowerCase());
        }
    }

}
