package day_2;

import java.util.Dictionary;
import java.util.HashMap;
import java.util.Map;

public class First_Non_Repeating_Chars {

    // Question 6: First Non-Repeating Character 🟢
    // Return the index of the first character that occurs exactly once in a string.
    // Return -1 if none exists.
    // Input: "swiss"
    // Expected output: 1
    // Explanation: w is the first non-repeating character

    public static String first_non_repeating_char(String strng){

        String str = strng.strip();

        Map<Character, Integer> chars = new HashMap<>();

        for(int i = 0; i < str.length(); i++){

            char current_character = str.charAt(i);

            if(chars.containsKey(current_character)){

                chars.put(current_character, chars.get(current_character) + 1);

            } else {

                chars.put(current_character, 1);

            }

        }

        for(char key : chars.keySet()){

            if(chars.get(key) == 1){

                return "1 \n " + key + " is the first non-repeating character";

            }

        }

        return "-1";

    }

}
