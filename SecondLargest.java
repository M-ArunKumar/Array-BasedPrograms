package Arrays;

import java.util.Scanner;

// Assume smallest values for first & second largest
//   If number > first → update second = first, first = number
//   Else if number > second and not equal to first → update second

public class SecondLargest {
    static void main(String[] args) {
        int[] numbers = {1,2,3,4,5};
        int firstNumber = Integer.MIN_VALUE;
        int secondNumber = Integer.MAX_VALUE;
        for (int arrayNum : numbers){
            if (arrayNum > firstNumber){
                secondNumber = firstNumber;
                firstNumber = arrayNum;
            } else if (arrayNum > secondNumber && arrayNum != firstNumber) {
                secondNumber = arrayNum;
            }
        }

        if (secondNumber == Integer.MIN_VALUE){
            System.out.println("No second largest number is available");
        }else {
            System.out.println("The second largest number in an array is " + secondNumber);
        }
    }
}
