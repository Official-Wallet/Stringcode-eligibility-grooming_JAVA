package day_3;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Valid_Anagram {

    // Question 8: Valid Anagram
    // Determine whether two strings contain exactly the same characters with the same frequencies.

    // Input: s = "listen", t = "silent"
    // Expected output: true

    public static boolean check_validity_anagram(String f_s, String s_s){

        boolean isValid_a = false;

        if(f_s.length() != s_s.length()){

            return isValid_a;

        }

        Map<Character, Integer> f_s_char_count = new HashMap<>();

        Map<Character, Integer> s_s_char_count = new HashMap<>();

        for(int i = 0; i < f_s.length(); i++){

            if(f_s_char_count.containsKey(f_s.charAt(i))){

                f_s_char_count.put(f_s.charAt(i), f_s_char_count.get(f_s.charAt(i)) + 1);

            } else {

                f_s_char_count.put(f_s.charAt(i), 1);

            }

        }

        for(int i = 0; i < s_s.length(); i++){

            if(s_s_char_count.containsKey(s_s.charAt(i))){

                s_s_char_count.put(s_s.charAt(i), s_s_char_count.get(s_s.charAt(i)) + 1);

            } else {

                s_s_char_count.put(s_s.charAt(i), 1);

            }

        }

        for(char key : f_s_char_count.keySet()){

            if(!Objects.equals(f_s_char_count.get(key), s_s_char_count.get(key))){

                isValid_a = false;

                break;

            } else {

                isValid_a = true;

            }

        }

        return isValid_a;

    }

}
