package day_2;

public class Reverse_Words_In_String {

    // Question 4: Reverse the Words in a String 🟡

    // Reverse the order of words in a sentence without reversing the individual characters
    // of each word. Remove unnecessary spaces.
    // Input: "  I love learning C#  "
    // Expected output: "C# learning love I"

    public static String reverse_string(String strng){

        String str = strng.strip();

        String word = "";

        String whitespace = "";

        String newString = "";

        for(int i = (str.length() - 1); i >= 0; i--){

            if(str.charAt(i) != ' '){

                word+= str.charAt(i);

                whitespace = "";

            } else if(str.charAt(i) == ' '){

                if(whitespace.equals("")){

                    for(int j = (word.length() -1); j >= 0; j--){

                        newString += word.charAt(j);

                    }

                    newString += " ";

                    whitespace = " ";

                    word = "";

                }

            }

        }

        for(int i = (word.length() -1); i >= 0; i--){

            newString += word.charAt(i);

        }

        return newString;

    }

}
