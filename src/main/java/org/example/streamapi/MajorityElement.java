package org.example.streamapi;

import java.lang.module.FindException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


/*
* What I have learnt from this question-->
* How to iterate through a map
* Bubble sort
* Upgraded version of Bubble sort
* Selection sort - learn this
*
* */
public class MajorityElement {
    public static void main(String[] args){

//        System.out.println(majorityElement(new int[] {3,3,2,1,1,1,1,2,3}));
        System.out.println(majorityElementV2(new int[] {1,2,2,4,4,5,2,2,2,2}));
//        selectionSort(new int[] {1,2,3,4,5});
//        bubbleSort(new int[] {5,4,3,2,1});
//        bubbleSortUpgraded(new int[] {1,2,3,6,5,4});

//        iterateMap();
    }

    public static int majorityElementV2(int[] nums){
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            // key , value
            map.put(nums[i],map.getOrDefault(nums[i],0)+1); // to remove if condition to check the presence of key, we can use this
            if(map.get(nums[i])>nums.length/2){
                return nums[i];
            }
        }
        return 0;
    }
    public static int majorityElementV1(int[] nums){
        Map<Integer, Integer> map = new HashMap<>();

        if(nums.length==1){
            return nums[0];
        }
        for (int i = 0; i < nums.length; i++) {
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }else{

                map.put(nums[i],map.get(nums[i])+1);
                if(map.get(nums[i])>nums.length/2){
                    return nums[i];
                }
            }
        }

        return 0;
    }


//    --- Worst & Bast case : O(n2) -----
    public static void selectionSort(int[] nums){
        for(int i=0; i<nums.length-1;i++){
            int index=i;
            for (int j = i+1; j <nums.length ; j++) {
                if(nums[index]>nums[j]){
                    index=j;
                }
            }
            int temp=nums[index];
            nums[index]=nums[i];
            nums[i]=temp;
        }

        Arrays.stream(nums).forEach(x-> System.out.println(x));
    }


    //    Best case -> O(n) & Worst case -> O(n2)
    public static void bubbleSortUpgraded(int[] nums){
        for (int i = 0; i < nums.length-1; i++) {
            boolean swap = false;
            for (int j = 0; j < nums.length-1-i; j++) {
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j]= nums[j+1];
                    nums[j+1]=temp;
                    swap= true;
                }
            }
            if(!swap){
                break;
            }
        }

        Arrays.stream(nums).forEach(x-> System.out.println(x));
    }

//    Worst case-> O(n2)
    public static void bubbleSort(int[] nums){
        for (int i = 0; i < nums.length-1; i++) {
            for (int j = 0; j < nums.length-1-i; j++) {
                if(nums[j]>nums[j+1]){
                    int temp = nums[j];
                    nums[j]= nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }

        Arrays.stream(nums).forEach(x-> System.out.println(x));
    }


// Iteration methods for a map
    public static void iterateMap(){
        Map<Integer, Integer> map = new HashMap<>(4);
        map.put(1,10);
        map.put(2,20);
        map.put(3,30);
        map.put(4,40);
        map.put(5,50);


        for (int x: map.keySet()){
            System.out.println("keys "+x);

        }

        for (int y : map.values()){
            System.out.println("values "+y);
        }

        for (Map.Entry<Integer, Integer> z:map.entrySet()){
            System.out.println("keys "+z.getKey());
            System.out.println("values "+z.getKey());
        }
    }

    public static int majorityElement(int[] nums) {
         Map<Integer, Integer> map = new HashMap<>();

         for (int i  = 0 ; i<nums.length; i++){
             if(map.containsKey(nums[i])){
                 map.put(nums[i],map.get(nums[i])+1);
             }else{
                 map.put(nums[i],1);
             }
         }

         int val = 0;
         int key = 0;

        for (Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()>val){
                val=entry.getValue();
                key = entry.getKey();
            }
        }
        return key;
    }


    public static int copiedAnswer(int[] nums){
        return Arrays.stream(nums)// int [] -> IntStream
                .boxed() // IntStream -> Stream<Integer> bcz groupingBy works only for Obj
                .collect(Collectors.groupingBy( // terminal Operation
                        x->x,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

}

/*Example 1:

Input: nums = [3,2,3]
Output: 3
Example 2:

Input: nums = [2,2,1,1,1,2,2]
Output: 2
 */
