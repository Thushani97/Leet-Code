package org.example.streamapi;

public class LongestCommonPrefix {
    public static void main(String[] args){
        System.out.println(longestCommonPrefix(new String[]{"flower","flow","flight"}));
    }

    public static String longestCommonPrefix(String[] strs) {
        StringBuilder commonPref = new StringBuilder();
        String smallWord ="";

        int length = 200;
        for (String w: strs){
            if(w.length()<length) {
                length=w.length();
                smallWord=w;
            }
        }
        System.out.println(smallWord);

        outer_loop:
        for (int i = 0; i < length; i++) {
            int index =0;
            while (index< strs.length){
                if((strs[index]).charAt(i)!=smallWord.charAt(i)){
                    break outer_loop;
                }else{
                    index++;
                }
            }
            commonPref.append(smallWord.charAt(i));
        }

        return commonPref.toString();
//        System.out.println(commonPref.toString());

    }


}


/*Example 1:
Input: strs = ["flower","flow","flight"]
Output: "fl"

Example 2:
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.*/
