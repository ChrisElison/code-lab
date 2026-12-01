/*
 * 2026-12-01 19:04
 *
 * Divides a number by another number, in this case 7/2, we'd
 * expect the result to be 3.5, but the actual result is 3.0
 *
 */

import java.util.*;

public class DoubleDivide {
    public static void main(String[] args) {
        int number1 = 7;
        int number2 = 2;

        /*
         * Shows 3.0 as the result
         */
        double result = (number1 / number2);
        System.out.println(number1 + "/" + number2 + " = " + result + " (Double)");
    
        /*
         * Casting the first int to double fixes this and displays 3.5 as expected!
         */
        double result2 = ((double)number1 / number2);
        System.out.println(number1 + "/" + number2 + " = " + result2 + " (Double)");
    }
}
