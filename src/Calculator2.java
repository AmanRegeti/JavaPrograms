//import java.util.Scanner;
//
//public class Calculator2 {
//    public static void main(String[] args) {
//        Scanner FindEquation = new Scanner(System.in);
//        System.out.println("What is you equation: ");
//        String Equation = FindEquation.nextLine();
////        double e1 =0;
////        double FirstNumber = 0;
////        double solution = 0;
////        int count = 0;
////        for (int i = 0; i < Equation.length(); i++, count++) {
////            if (Character.isDigit(Equation.charAt(i))) {
////               int numberofNumbers = allNumbers(i, Equation);
////                e1 = findFirstNumber(i,Equation);
////                FirstNumber = e1;
////
////            }
////            if (count == 1) {
////                for (int j = i; j < Equation.length(); j++) {
////                    char e2 = Equation.charAt(j);
////                    if (e2 == '/' || e2 == '*') {
////                       solution = checkOperator(e2, FirstNumber, e1);
////                    }
////                }
////            }
////        }
////        System.out.println(solution);
//        double e1 = Double.parseDouble(Equation.substring(0, opIndex));
//
//        double e2 = Double.parseDouble(Equation.substring(opIndex + 1));
//
//    }
////    private static double findFirstNumber(int i, String Equation){
////
////    }
//    private static int allNumbers(int i,  String Equation){
//        int numberOfNumbers = 0;
//        for (; i < Equation.length(); i++, numberOfNumbers++) {
//            if (!Character.isDigit(Equation.charAt(i))){
//                return numberOfNumbers;
//            }
//        }
//        return numberOfNumbers;
//    }
//
//    private static double checkOperator(char operator, double FirstNumber, double SecondNumber) {
//        double solution = 0;
//        if (operator == '+') {
//            solution = FirstNumber + SecondNumber;
//        } else if (operator == '-') {
//            solution = FirstNumber - SecondNumber;
//        } else if (operator == '*') {
//            solution = FirstNumber * SecondNumber;
//        } else if (operator == '/') {
//            solution = FirstNumber / SecondNumber;
//        }
//        return solution;
//    }
//}
