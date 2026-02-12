package Arrays;

import java.util.Scanner;

public class duplicateElementInArray {
    static void main(String[] args) {
        int[] value = {1,2,3,3,4,4,5};
        boolean[] visited = new boolean[value.length];
        boolean hasDuplicate = false;
        for (int i = 0; i < value.length; i++) {
            if (visited[i]){
                continue;
            }
            int count = 1;
            for (int j = i+1; j < value.length; j++) {
                if (value[i] == value[j]){
                    count++;
                    visited[j] = true;
                }
            }
            if (count > 1) {
                System.out.println("Duplicate elements are : " + value[i] + " Number of occurance : " + count);
                hasDuplicate = true;
            }
        }
        if (!hasDuplicate){
            System.out.println("No Duplicates found");
        }
    }
}
