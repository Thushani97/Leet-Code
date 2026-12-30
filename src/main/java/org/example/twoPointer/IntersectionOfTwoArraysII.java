package org.example.twoPointer;

import java.util.ArrayList;
import java.util.List;

public class IntersectionOfTwoArraysII {
    public static void main(String[] args){
        intersect(new int[]{9,9,9,9},new int[]{9,9});
    }

    public static int[] intersect(int[] nums1, int[] nums2) { // nums1 = [4,9,5], nums2 = [9,4,9,8,4]

        List<Integer> output = new ArrayList<>();
        for (int x:nums1){
           for (int y=0; y< nums2.length; y++){
                if (x==nums2[y]){
                    output.add(nums2[y]);
                    nums2[y]=-1;
                    break;
                }
           }
       }

        output.stream().forEach(s-> System.out.println(s));

        int[] result = new int[output.size()];
        for (int x=0;x<output.size();x++){
            result[x]=output.get(x);
        }
        return result;


    }

}

/*

Example 1:
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2,2]

Example 2:
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [4,9]
Explanation: [9,4] is also accepted.
*/
