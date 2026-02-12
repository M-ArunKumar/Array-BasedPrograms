package Arrays;


import java.util.*;

public class mergeArray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first array size : ");
        int a = sc.nextInt();
        Integer[] aSize = new Integer[a];
        System.out.println("Enter the Values  : ");
        for (int i = 0; i < a; i++) {
            aSize[i] = sc.nextInt();
        }

        System.out.println("Enter the second array size : ");
        int b = sc.nextInt();
        Integer[] bSize = new Integer[b];
        System.out.println("Enter the Values  : ");
        for (int i = 0; i < a; i++) {
            bSize[i] = sc.nextInt();
        }

        List<Integer> mergedarray = new ArrayList<>();
        mergedarray.addAll(Arrays.asList(aSize));
        mergedarray.addAll(Arrays.asList(bSize));

        Set<Integer> uniqueValues = new HashSet<>(mergedarray);

        List<Integer> sortedValues = new ArrayList<>(uniqueValues);
        Collections.sort(sortedValues);

        System.out.println("The merged set after removing duplicates : " + sortedValues);
    }
}
