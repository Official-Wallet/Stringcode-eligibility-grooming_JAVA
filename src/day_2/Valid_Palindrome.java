package day_2;

public class Valid_Palindrome {

    // Question 5: Valid Palindrome 🟢
    // Determine whether a string reads the same forward and backward,
    // ignoring spaces, punctuation and letter casing.
    // Input: "A man, a plan, a canal: Panama"
    // Expected output: true

    public static boolean palindrome(String strng){

        String str = strng.strip().toLowerCase();

        String p_m = ".,;:!?'\"`()[]{}<>/\\|-–—_=+*&%$#@^~…•·‚„“”‘’«»‹›¡¿‽‡†§¶©®™°¢£€¥₹₦";

        String p_s = "";

        String c_s = "";

        for(int i = 0; i < str.length(); i++){

            if(p_m.contains(String.valueOf(str.charAt(i))) || str.charAt(i) == ' '){

                continue;

            } else {

                p_s += str.charAt(i);

            }

        }

        for(int i = (p_s.length() - 1); i >= 0; i--){

            c_s += p_s.charAt(i);

        }

        return p_s.equals(c_s);

    }

}
