package Arrays;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class commonDuplicates {
    static void main(String[] args) {
        int[] aSize = {1,2,3,4,5};
        int[] bSize = {4,5,6,7,8};

        Set<Integer> duplicates = new HashSet<>();
        for (int num : aSize){
            duplicates.add(num);
        }

        Set<Integer> common = new HashSet<>();
        for (int val : bSize){
            if (duplicates.contains(val)){
                common.add(val);
            }
        }

        System.out.println("the common duplicate in the arrays are : " + common);
    }
}
