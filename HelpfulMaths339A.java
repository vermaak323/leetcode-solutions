import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class HelpfulMaths339A {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine();
        int arr[] = new int[inputString.length()];
        ArrayList<Integer> outputString = new ArrayList<>();
        for (int i = 0; i < inputString.length(); i++) {
            if (i % 2 != 0) {
                continue;
            } else {
                outputString.add(Character.getNumericValue(inputString.charAt(i)));
            }
        }
        Collections.sort(outputString);

        for (int i = 0; i < outputString.size(); i++) {
            if (i == outputString.size() - 1) {
                System.out.print(outputString.get(i));

            } else {
                System.out.print(outputString.get(i));
                System.out.print("+");

            }
        }

    }
}
