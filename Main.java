package Calculator;

import java.util.Scanner;

public class Main {
    private static Float GetMortgage(Scanner scanner) {
        System.out.println("Enter your mortgage: ");
        String mortgage_input = scanner.nextLine();
        return Float.parseFloat(mortgage_input);
    }

    private static Float GetInterest(Scanner scanner) {
        System.out.println("Enter your interest rate: ");
        String interest_input = scanner.nextLine();
        Float interest_value = Float.parseFloat(interest_input);
        if (interest_value <= 0 || interest_value >= 1) {
            throw new IllegalArgumentException("Interest Rate out of bound");
        }
        return interest_value;
    }

    private static Float GetYears(Scanner scanner) {
        System.out.println("Enter how many years its for: ");
        String length_input = scanner.nextLine();
        return Float.parseFloat(length_input);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Float mortgage = 0.0f;
        Float interest = 0.0f;
        Float length = 0.0f;
        for (int i = 0; i < 5; i += 1) {
            try {
                mortgage = GetMortgage(scanner);
                break;
            } catch (Exception e) {
                System.out.println("Invalid Mortgage value, try again:");
                if (i == 4) {
                    System.out.println("You have reached the maximum available attempts.Goodbye");
                    return;
                }
            }
        }
        for (int i = 0; i < 5; i += 1) {
            try {
                interest = GetInterest(scanner);
                break;
            } catch (Exception e) {
                System.out.println(e);
                if (i == 4) {
                    System.out.println("You have reached the maximum available attempts.Goodbye");
                    return;
                }
            }
        }
        for (int i = 0; i < 5; i += 1) {
            try {

                length = GetYears(scanner);
                break;
            } catch (Exception e) {
                System.out.println("Invalid Mortgage year value, try again:");
                if (i == 4) {
                    System.out.println("You have reached the maximum available attempts.Goodbye");
                    return;
                }
            }
        }
        Float interest_value = mortgage * (1 + (interest * length));
        System.out.println("Here is your total accrued interest: " + interest_value);
        scanner.close();
    }
}
