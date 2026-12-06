package day_3;

public class Two_Sum {

    // Question 7: Two Sum

    // Given an integer array and a target value, return
    // the indices of two distinct elements whose sum equals the target.
    // Input: nums = [2, 7, 11, 15], target = 9
    // Expected output: [0, 1]

    public static int[] sum(int[] arr, int t){

        int[] indcs = new int[2];

        boolean isFound = false;

        for(int outr = 0; outr < arr.length; outr++){

            for(int inr = (outr + 1); inr < arr.length; inr++){

                if((arr[outr] + arr[inr]) == t){

                    indcs[0] = outr;

                    indcs[1] = inr;

                    isFound = true;

                    break;

                }

            }

            if(isFound){

                break;

            }

        }

        return indcs;

    }

}
