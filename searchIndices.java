package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class searchIndices {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {1,2,3,4,5};
        System.out.println("The Array values are: " + Arrays.toString(numbers));
        System.out.println("Enter the number to find the indices : ");
        int find = sc.nextInt();
        boolean isAvailable = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == find){
                System.out.println("The indices of the number " + find + " is " + i );
                isAvailable = true;
            }
        }
        if (!isAvailable){
            System.out.println("Number not found in the array!");
        }
    }
}
