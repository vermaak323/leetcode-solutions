import java.util.ArrayList;
import java.util.Scanner;

public class boyOrGirl236A {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String inputString = sc.next();
        ArrayList<Character> tempList = new ArrayList<>();
        for (int i = 0; i < inputString.length(); i++) {
            if (!tempList.contains(inputString.charAt(i))) {
                tempList.add(inputString.charAt(i));
            }
        }
        if (tempList.size() % 2 == 0) {
            System.out.println("CHAT WITH HER!");
        } else {
            System.out.println("IGNORE HIM!");
        }

    }

}
