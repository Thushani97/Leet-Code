package org.example.twoPointer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IntersectionOfTwoArraysII {
    public static void main(String[] args){
        intersect(new int[]{4,9,5},new int[]{9,4,9,8,4});
    }

    // time complexity - O (n+m)
    // space complexity - O (n)
    public static int[] intersect(int[] nums1, int[] nums2) { // nums1 = [4,9,5], nums2 = [9,4,9,8,4]

        Map<Integer,Integer> map1 = new HashMap<>(); // 9-4
        List<Integer> output = new ArrayList<>();
        for (int x: nums1){
            map1.put(x,map1.getOrDefault(x,0)+1);
        }

        for (int x: nums2){ // 9,9
            if (map1.containsKey(x)){
                output.add(x);
                if(map1.getOrDefault(x,0)-1 == 0){
                    map1.remove(x);
                }else{
                    map1.put(x,map1.getOrDefault(x,0)-1);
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



    public static int[] intersect1(int[] nums1, int[] nums2) { // nums1 = [4,9,5], nums2 = [9,4,9,8,4]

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
