import java.util.Scanner;

public class capitalization281A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        StringBuilder outputString = new StringBuilder(inputString);
        char firstLetter = outputString.charAt(0);
        outputString.setCharAt(0, Character.toUpperCase(firstLetter));
        System.out.println(outputString);

    }
}