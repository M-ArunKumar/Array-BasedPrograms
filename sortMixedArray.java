package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Separate numbers and letters
// Sort both lists
// Merge back into one combined sorted list

public class sortMixedArray {
    static void main(String[] args) {
        Object[] mixedArray = {1, 3, 5, 2, "a", "c", "b"};
        List<Integer> numbers = new ArrayList<>();
        List<String> letters = new ArrayList<>();
        for (Object obj : mixedArray){
            if (obj instanceof Integer){
                numbers.add((Integer)obj);
            } else if (obj instanceof String) {
                letters.add((String)obj);
            }
        }
        Collections.sort(numbers);
        Collections.sort(letters);
        List<Object> sortArray = new ArrayList<>();
        sortArray.addAll(numbers);
        sortArray.addAll(letters);
        System.out.println("The sorted mixed array is : " + sortArray);
    }
}
