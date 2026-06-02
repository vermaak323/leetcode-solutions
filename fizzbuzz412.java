import java.util.ArrayList;
import java.util.List;

public class fizzbuzz412 {
    public static List<String> fizzBuzz(int n) {
        List<String> fizzBuzz = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                System.out.println("divisible 15");
                fizzBuzz.add("FizzBuzz");
            } else if (i % 10 == 5 || n % 10 == 0) {
                System.out.println("divisible 5");
                fizzBuzz.add("Buzz");
            } else if (i % 3 == 0) {
                System.out.println("divisible 3");
                fizzBuzz.add("Fizz");
            } else {
                fizzBuzz.add(Integer.toString(i));
            }
        }
        return fizzBuzz;
    }

    public static void main(String args[]) {
        System.out.println(fizzBuzz(5));
    }

}
