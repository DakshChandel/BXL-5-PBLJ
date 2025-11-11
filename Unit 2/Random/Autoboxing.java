import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Autoboxing{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> integerList = new ArrayList<>();
        String input;

        System.out.println("Enter integers to sum (type 'done' to finish):");

        while (true) {
            input = scanner.nextLine();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            try {
                Integer parsedInteger = Integer.parseInt(input);
                integerList.add(parsedInteger);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter an integer.");
            }
        }

        int sum = 0;
        for (Integer number : integerList) {
            sum += number;
        }

        System.out.println("Total sum: " + sum);
    }
}