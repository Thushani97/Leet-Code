package org.example.secondtry;

import java.util.List;

public class LengthofLastWord {

    public static void main(String[] args){
        lengthOfLastWordV2("luffy is still joyboy ");
    }

    // Space complexity = O(1)
    public static int lengthOfLastWordV2(String s) {
        int count = 0;
        for (int i = s.length()-1; i >=0 ; i--) {
            if(s.charAt(i)!=' '){
                count++;
            } else if (count!=0) {
                break;
            }

        }
        System.out.println(count);
        return count;
    }

    // Space complexity = O(n)
    public static int lengthOfLastWordV1(String s) {
        String[] list=s.trim().split(" "); // space complexity = O(n)
        int result = list[list.length-1].length();
        System.out.println(list[list.length-1].length());
        return result;
    }
}


/*
Example 1:
Input: s = "Hello World"
Output: 5
Explanation: The last word is "World" with length 5.

Example 2:
Input: s = "   fly me   to   the moon  "
Output: 4
Explanation: The last word is "moon" with length 4.

Example 3:
Input: s = "luffy is still joyboy"
Output: 6
Explanation: The last word is "joyboy" with length 6.
*/
