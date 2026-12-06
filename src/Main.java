import day_1.Missing_Number;
import day_1.Second_Largest_Element;
import day_1.Zeros_To_End;
import day_2.First_Non_Repeating_Chars;
import day_2.Reverse_Words_In_String;
import day_2.Valid_Palindrome;
import day_3.Two_Sum;
import day_3.Valid_Anagram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

//       I00                0              \\        //            //||
//       I   0             0  0             \\      //            // ||
//       I I0  0          0 00 0             \\    //            //  ||
//       I I 0  0        0 0  0 0             \\  //                 ||
//       I I  0 0       0 000000 0             ||||                  ||
//       I I 0  0      0 0      0 0            ||||                  ||
//       I I0  0      0 0        0 0           ||||                  ||
//       I   0       0 0          0 0          ||||                  ||
//       I00        0 0            0 0         ||||             I)))))))))))I






        //For Second_Largest_Eement (QUESTION NUMBER 1)

        int[] list = {10, 5, 20, 8, 20, 15};

//        System.out.println(Second_Largest_Element.locate_sec_largest(list));

        //Sir, please I tried using ArrayList<int> rather than int[],
        // but I couldn't declare the list and initialise it immediately. Please sir is that normal??
        // And sir, please what is the diference between int[] and ArrayList<int> and List<int>

        //==============================================================================================================





        //For Zeros_To_End (QUESTION NUMBER 2)

        List<Integer> list2 = new ArrayList<>();

        list2.add(0);
        list2.add(1);
        list2.add(0);
        list2.add(3);
        list2.add(12);
        list2.add(0);
        list2.add(5);

//        System.out.println(Zeros_To_End.move_zeros_to_end(list2));

        //==============================================================================================================









        //For Zeros_To_End (QUESTION NUMBER 2)

        List<Integer> list3 = new ArrayList<>();

        list3.add(3);
        list3.add(0);
        list3.add(1);
        list3.add(4);
        list3.add(5);

//        System.out.println(Missing_Number.locate_missing_num(list3));






        //==============================================================================================================

//       I00                0              \\        //            //000
//       I   0             0  0             \\      //            //     00
//       I I0  0          0 00 0             \\    //            //        00
//       I I 0  0        0 0  0 0             \\  //                        00
//       I I  0 0       0 000000 0             ||||                        00
//       I I 0  0      0 0      0 0            ||||                    00
//       I I0  0      0 0        0 0           ||||                00
//       I   0       0 0          0 0          ||||              00
//       I00        0 0            0 0         ||||             I)))))))))))I



        //For Reverse_Words_In_String (QUESTION NUMBER 1)
        System.out.println(Reverse_Words_In_String.reverse_string("  I love learning C#  "));

        //For Valid_Palindrome (QUESTION NUMBER 2)
        System.out.println(Valid_Palindrome.palindrome("A man, a plan, a canal: Panama"));

        //For First_Non_Repeating_Chars (QUESTION NUMBER 3)
        System.out.println(First_Non_Repeating_Chars.first_non_repeating_char("swiss"));



//       I00                0              \\        //       00000
//       I   0             0  0             \\      //              00
//       I I0  0          0 00 0             \\    //                  00
//       I I 0  0        0 0  0 0             \\  //                 00
//       I I  0 0       0 000000 0             ||||              00
//       I I 0  0      0 0      0 0            ||||                 00
//       I I0  0      0 0        0 0           ||||                    00
//       I   0       0 0          0 0          ||||                 00
//       I00        0 0            0 0         ||||           00000



        //For Two_Sum (QUESTION NUMBER 1)
        System.out.println(Arrays.toString(Two_Sum.sum(new int[]{2, 7, 11, 15}, 9)));

        //For Reverse_Words_In_String (QUESTION NUMBER 2)
        System.out.println(Valid_Anagram.check_validity_anagram("listen", "silent"));

    }

}