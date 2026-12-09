package javapractice2026;

import java.util.Arrays;

public class TestString {

    public static void main(String[] args){
    String str = "This isis new year celebrations in USAA.";
    String[] newString = new String[]{Arrays.toString(str.split(","))};
    System.out.println(Arrays.toString(newString));



    //char[] chars = str.toCharArray();
        //System.out.println(chars);



    int count = 0;

    for(String word: newString) {
        char[] chars = str.toCharArray();

        for (int i = 0; i < word.length(); i++) {
            for (int j = i + 1; j < chars.length; j++) {
                while (chars[i] == chars[j]) {
                    System.out.println("Duplicate character is: " + chars[i]);
                    count++;
                    break;
                }
            }
        }
    }



    }
}
