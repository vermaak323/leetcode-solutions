import java.util.Scanner;

public class SoldierAndBanana546A {

    public static int calcDollars(int costOfFirstBanana, int initialDollars, int wantedBananas) {
        int dollarsNeeded = 0;
        int totalCost = 0;
        for (int i = 1; i <= wantedBananas; i++) {
            totalCost += i * costOfFirstBanana;
        }
        dollarsNeeded = totalCost - initialDollars;
        if (dollarsNeeded < 0) {
            return 0;
        }
        return dollarsNeeded;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int costOfFirstBanana = sc.nextInt();
        int initialDollars = sc.nextInt();
        int wantedBananas = sc.nextInt();
        System.out.println(calcDollars(costOfFirstBanana, initialDollars, wantedBananas));

    }

}
