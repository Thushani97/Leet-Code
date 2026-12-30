package org.example.arrays;

import java.util.HashSet;
import java.util.Set;

public class MissingNumber {
    public static void main(String[] args){
        System.out.println(missingNumber(new int[] {3,0,2}));
    }

    public static int missingNumber(int[] nums) { // 3,0,1
        Set<Integer> set = new HashSet<>();
        for(int i =0;i<=nums.length;i++){
            set.add(i); // 0,1,2,3
        }
        for (int num : nums) {
            if(!set.remove(num)){
                return num;
            }
        }
        return set.iterator().next(); // to output one element in the set
    }

    public static int missingNumber1(int[] nums) { // 3,0,1
        Set<Integer> set = new HashSet<>();
        for(int i =0;i<=nums.length;i++){
            set.add(i); // 0,1,2,3
        }
        for (int i = 0; i < nums.length; i++) {
            set.remove(nums[i]);
        }
        for (int i : set) {
            System.out.println(i);
            return i;
        }
        return 0;
    }
}

/*
Example 1:

Input: nums = [3,0,1]
Output: 2

Example 3:

Input: nums = [9,6,4,2,3,5,7,0,1]
Output: 8
*/
