package day_1;

import java.util.ArrayList;
import java.util.List;

public class Zeros_To_End {

    // Question 2: Move Zeroes to the End 🟢

    // Move all zeroes to the end of an array while maintaining the relative order
    // of the non-zero elements. Modify the array in place.
    // - Input: [0, 1, 0, 3, 12, 0, 5]
    // - Expected output: [1, 3, 12, 5, 0, 0, 0]

    public static List<Integer> move_zeros_to_end(List<Integer> array){

        List<Integer> zeros = new ArrayList<>();

        for(int i = 0; i < array.size(); i++){

            if(array.get(i) == 0){

                zeros.add(array.get(i));

                array.remove(i);

            }

        }

        array.addAll(zeros);

        return array;

    }

}
