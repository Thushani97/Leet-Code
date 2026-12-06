package org.example.streamapi;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class MajorityElement {
    public static void main(String[] args){

//        System.out.println(majorityElement(new int[] {3,3,2,1,1,1,1,2,3}));
        selectionSort(new int[] {3,1,4,5,2});
//        iterateMap();
    }

    public static void selectionSort(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[i]>nums[j]){
                    int tem = nums[i];
                    nums[i] = nums[j];
                    nums[j] = tem;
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
