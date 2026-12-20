import java.util.Scanner;
public class Calculator3 {
    public static void main(String[] args) {
        Scanner FindEquation = new Scanner(System.in);
        System.out.print("What is your equation: ");
        String Equation = FindEquation.nextLine().replaceAll("\\s+", "");
        int opIndex = allNumbers(0, Equation);
        double e1 = Double.parseDouble(Equation.substring(0, opIndex));
        char operator = Equation.charAt(opIndex);
        double e2 = Double.parseDouble(Equation.substring(opIndex + 1));
        double solution = checkOperator(operator, e1, e2);
        System.out.println("Solution: " + solution);
    }

    private static int allNumbers(int i, String Equation) {
        int numberOfNumbers = 0;
        for (; i < Equation.length(); i++, numberOfNumbers++) {
            if (!Character.isDigit(Equation.charAt(i)) && Equation.charAt(i) != '.') {
                return numberOfNumbers;
            }
        }
        return numberOfNumbers;
    }

    private static double checkOperator(char operator, double FirstNumber, double SecondNumber) {
        double solution = 0;
        if (operator == '+') {
            solution = FirstNumber + SecondNumber;
        } else if (operator == '-') {
            solution = FirstNumber - SecondNumber;
        } else if (operator == '*') {
            solution = FirstNumber * SecondNumber;
        } else if (operator == '/') {
            solution = FirstNumber / SecondNumber;
        }
        return solution;
    }
}