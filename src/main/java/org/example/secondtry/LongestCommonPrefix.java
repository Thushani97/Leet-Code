package org.example.secondtry;

public class LongestCommonPrefix {
    public static void main(String[] args){
//        System.out.println(longestCommonPrefixV1(new String[]{"flower","flowk","flowht"}));
//        System.out.println(longestCommonPrefixV2(new String[]{"dog","racecar","car"}));
        System.out.println(longestCommonPrefixV2(new String[]{"flower","",""}));
    }

    public static String longestCommonPrefixV2(String[] strs) {

        if(strs.length==0 || strs == null){
            return "";
        }

        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 0; j < strs.length; j++) {
                if(strs[j].length()==i || strs[j].charAt(i)!=c){ // removed the length issue by
                    // choosing 1st element as the reference
                   return strs[0].substring(0,i);
                }
            }
        }
//        return null; // If the input is [""] output shold be ""
        return strs[0];
    }

    public static String longestCommonPrefixV1(String[] strs) {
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
