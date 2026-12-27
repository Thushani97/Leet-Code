package org.example.twoPointer;

import java.util.Arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class WordPattern {

    public static void main(String[] args){

        System.out.println(wordPattern2("aac"," dog dog dogy "));
    }
    public static boolean wordPattern2(String pattern, String s) {
        Map<Character,String> map1 = new HashMap<>();
        Map<String, Character> map2 = new HashMap<>();
        String[] words = s.trim().split(" ");
        if (pattern.length()!=words.length){
            return false;
        }
        for (int i = 0; i < words.length; i++) {
            if(!map1.containsKey(pattern.charAt(i))){
                map1.put(pattern.charAt(i),words[i]);
            }else if(!map1.get(pattern.charAt(i)).equals(words[i])) {
                return false;
            }
            if(!map2.containsKey(words[i])){
                map2.put(words[i],pattern.charAt(i));
            }else if(!map2.get(words[i]).equals(pattern.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // 2026/12/25 : Learnt about Object.equals (a,b) is good option when 'a' is null.
    public static boolean wordPattern1(String pattern, String s) {
        String[] words = s.trim().split(" ");

        if(pattern.length()!=words.length) return false;
        Map<Character,String> map = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            if(!map.containsKey(pattern.charAt(i)) && !map.containsValue(words[i]) ) {
                map.put(pattern.charAt(i), words[i]);
//            } else if (!map.get(pattern.charAt(i)).equals( words[i])) {
            } else if (!Objects.equals(map.get(pattern.charAt(i)), words[i])) {
                return false;
            }
        }
        return true;
    }

    public static boolean wordPattern(String pattern, String s) {
        char[] patternArr = pattern.toCharArray();
        String[] sArr = s.trim().split(" ");
        Map<Character,String> map = new HashMap<>();

        if(sArr.length!= patternArr.length) return false;
        for(int i=0; i< patternArr.length; i++){
            if(!map.containsKey(patternArr[i])) {
                if(map.containsValue(sArr[i])){
                    return false;
                }
                map.put(patternArr[i],sArr[i]);
            }
            else if((map.containsKey(patternArr[i]) && !Objects.equals(map.get(patternArr[i]), sArr[i]))) return false;
        }
        return true;
    }
}


/*
mple 1:
Input: pattern = "abba", s = "dog cat cat dog"
Output: true

Explanation:
The bijection can be established as:
        'a' maps to "dog".
        'b' maps to "cat".

Example 2:
Input: pattern = "abba", s = "dog cat cat fish"
Output: false

Example 3:
Input: pattern = "aaaa", s = "dog cat cat dog"
Output: false*/
