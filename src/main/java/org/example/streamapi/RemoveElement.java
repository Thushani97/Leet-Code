package org.example.streamapi;

import java.io.FilterOutputStream;
import java.util.Arrays;


/*
* In place array manipulation -> usually do not use streams
*
* */
public class RemoveElement {

    public static void main(String[] args){
//        System.out.println(removeElementV1(new int[] {2},20));
        System.out.println(removeElementV2(new int[] {2,4,1,2,1,23,3},2));
    }

    public static int removeElementV2(int[] nums, int val){
        int[] result = Arrays.stream(nums).
                filter(x->x!=val).
                toArray();

        System.arraycopy(result,0,nums, 0, result.length);
        Arrays.stream(nums).forEach(x-> System.out.println(x));
        return result.length;
    }
    public static int removeElementV1(int[] nums, int val){
        int count = 0;
        for(int x: nums){
            if(x!=val){
                nums[count++]=x;
            }
        }
        Arrays.stream(nums).forEach(x-> System.out.println(x));
        return count;
    }
}


//Example 1:
//
//Input: nums = [3,2,2,3], val = 3
//Output: 2, nums = [2,2,_,_]
//Explanation: Your function should return k = 2, with the first two elements of nums being 2.
//It does not matter what you leave beyond the returned k (hence they are underscores).
//Example 2:
//
//Input: nums = [0,1,2,2,3,0,4,2], val = 2
//Output: 5, nums = [0,1,4,0,3,_,_,_]
//Explanation: Your function should return k = 5, with the first five elements of nums containing 0, 0, 1, 3, and 4.
//Note that the five elements can be returned in any order.
//It does not matter what you leave beyond the returned k (hence they are underscores).