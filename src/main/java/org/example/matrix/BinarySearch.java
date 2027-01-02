package org.example.matrix;

public class BinarySearch {

    public static void main(String[] args){
        System.out.println(findNumber(new int[]{5},5));
    }

    public static int findNumber(int[] nums, int target){

        int left = 0;
        int right = nums.length-1;//5


       while (left<=right){
           int middle = (left+right)/2;
           if (target<nums[middle]){
               right =middle-1;
           } else if (target>nums[middle]) {
               left=middle+1;
           }else {
               return middle;
           }
       }
        return -1;
    }
}

/*
Example 1:
Input: nums = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in nums and its index is 4

Example 2:
Input: nums = [-1,0,3,5,9,12], target = 2
Output: -1
*/
