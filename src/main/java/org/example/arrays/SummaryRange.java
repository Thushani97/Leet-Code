package org.example.arrays;

import java.util.ArrayList;
import java.util.List;

public class SummaryRange {
    public static void main(String[] args){
//        List<String> result = summaryRanges1(new int[]{0,1,2,4,5,7});
//        List<String> result = summaryRanges(new int[]{-2147483648,-2147483647,2147483647});
        List<String> result = summaryRanges2(new int[]{0,2,3,4,6,8,9});
        for (String string:result)
            System.out.println(string);
    }
    public static List<String> summaryRanges2(int[] nums) {
        List<String> output = new ArrayList<>();
        int count = 0;
        while (count<nums.length){
            String start = String.valueOf(nums[count]);
            String end = "";
            while ( count+1<nums.length && nums[count]+1==nums[count+1] ){ // check for index out bound ex
                count++;
                end=String.valueOf(nums[count]);
            }
            count++;
            if (!end.isEmpty())
                output.add(start+"->"+end);
            else
                output.add(start);
        }

        return output;
    }

    public static List<String> summaryRanges1(int[] nums) {
        List<String> output = new ArrayList<>();
        for (int i=0 ; i< nums.length-1; i++){
            if( (long)nums[i]+1 != nums[i+1]){
                output.add(String.valueOf(nums[i]));
            }
            else{
                String start=String.valueOf(nums[i]);
                while (i+1 != nums.length && (long)nums[i]+1 == nums[i+1]){
                    i++;
                }
                String end = String.valueOf(nums[i]);
                String entry = start + "->" + end;
                output.add(entry);
            }
        }

        return output;
    }


}


/*
Example 1:

Input: nums = [0,1,2,4,5,7]
Output: ["0->2","4->5","7"]
Explanation: The ranges are:
        [0,2] --> "0->2"
        [4,5] --> "4->5"
        [7,7] --> "7"

Example 2:

Input: nums = [0,2,3,4,6,8,9]
Output: ["0","2->4","6","8->9"]
Explanation: The ranges are:
        [0,0] --> "0"
        [2,4] --> "2->4"
        [6,6] --> "6"
        [8,9] --> "8->9"
*/
