package org.example.arrays;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicatesfromSortedArrayII {
    public static void main(String[] args){
//        int[] out = removeDuplicates(new int[]{1,2,2,3,3,3,3,4});
        int out = removeDuplicates(new int[]{-3,-1,0,0,0,3,3});
//        int[] out = removeDuplicates(new int[]{0,0,1,1,2,2,2,3,3,3,4,4});

    }

//    Brute force method
    public static int removeDuplicates(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for (int val:nums){
            map.put(val,map.getOrDefault(val,0)+1);
            set.add(val);
        }

        List<Integer> sortedList = set.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(sortedList);
        int count = 0;
        for (int i :sortedList) {
            if(map.get(i)==1){
                nums[count]=i;
                count++;
            }else {
                int x=0;
                while (x<2){
                    nums[count+x]=i;
                    x++;
                }
                count+=2;
            }
        }
        Arrays.stream(nums).forEach(x-> System.out.println(x));

        return count;
    }


    public static int[] removeDuplicates1(int[] nums) {

        int fast = 1;
        int slow = 0;

        int count = 1;
        while (fast < nums.length) {
            if(nums[slow]!=nums[fast]){ // 1 , 2 // 3 4 //
                fast++;// 2
                slow++;// 1
            }else if (nums[slow]==nums[fast]){
                while (fast!=nums.length && nums[slow]==nums[fast] ){ //1 ,3 // 3,4 //3,5 // 3,7
                    count++;// 2 // 4
                    fast++;// 4 5 6 7
                }

                if(count==2){
                    slow+=2;//3
                    fast++;//4
                    count=1;
                }else {
                    slow+=2; //5
                    nums[slow]=nums[fast];
                    fast++;
                    count=1;
                }
            }
        }
        return nums;
    }
}


/*            0,1,2,3,4,5,6,7
Input: nums = [1,2,2,3,3,3,3,4]
Output: 5, nums = [1,1,2,2,3,_]

Input: nums = [0,0,1,1,1,1,2,3,3]
Output: 7, nums = [0,0,1,1,2,3,3,_,_]
*/
