package org.example.matrix;

public class SearchA2DMatrix {
    public static void main(String[] args){
        System.out.println(searchMatrix(new int[][] {{1,3,5,7},{10,11,16,20},{23,30,34,60}}, 11));
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        int col = matrix[0].length-1;
        int rows = matrix.length;

        int top = 0;
        int bottom = rows-1;

        while (true){
            int middleRow = top+(top-bottom)/2;
            if(target<matrix[middleRow][col]){
                top=middleRow-1;
            } else if (target>matrix[middleRow][col]) {
                bottom=middleRow+1;
            }else {}
        }
    }

//    Brute force algorithm
//    Time complexity - O(n x m)
//    Space complexity - O(1)
    public static boolean searchMatrix1(int[][] matrix, int target) {
        for (int[] arr: matrix){
            for (int x: arr){
                if(target==x) return true;
            }
        }
        return false;
    }
}

/*
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true

Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
Output: false
*/
