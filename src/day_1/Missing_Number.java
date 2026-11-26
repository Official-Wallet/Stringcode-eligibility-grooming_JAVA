package day_1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Missing_Number {

    // Question 3: Find the Missing Number 🟢

    // Given an array containing distinct numbers from 0 to n, identify the single missing number.
    // - Input: [3, 0, 1, 4, 5]
    // - Expected output: 2

    public static int locate_missing_num(List<Integer> array){

        int missing = 0;

        for(int i = 0; i < Collections.max(array); i++){

            if(!array.contains(i)){missing = i;}

        }

        return missing;

    }

    //Sir, this is a way to return a number, even when there is no misssing number
    //Think of it like an improvement of the one I did in the C#
    //But the problem is, I think it communicates the wrong information

}
