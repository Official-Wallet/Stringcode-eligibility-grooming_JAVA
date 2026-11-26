package day_1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Second_Largest_Element {

    // Question 1: Find the Second Largest Element 🟢

    // Given an integer array, return the second-largest distinct element without sorting the array.
    // - Input: [10, 5, 20, 8, 20, 15]
    // - Expected output: 15

    public static int locate_sec_largest(int[] array){

        List<Integer> non_distinct = new ArrayList<Integer>();

        for(int i = 0; i < array.length; i++){

            if(!non_distinct.contains(array[i])){

                non_distinct.add(array[i]);

            }

        }

        int max;

        if(!non_distinct.isEmpty()){

            max = Collections.max(non_distinct);

        } else return 0;

        if(non_distinct.size() != 1){

            non_distinct.remove(non_distinct.indexOf(max));

        } else return max;

        max = Collections.max(non_distinct);

        return max;

    }

}
