package arrays.simple;

import java.sql.Array;

/*
* check wether arrray is sorted or not
* */
public class Sortedornot {
    public boolean isSorted(int[] arr){
        //build logic here
        if(arr.length<=1 || arr==null) return true;

        for(int i=1; i<arr.length;i++){
            if(arr[i-1]>arr[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        /*
        * simple logic  a=[1,2,3,4,5,6] just compare adjucent pairs in each iteration
        * egde cases if array size =1 then already sorted, if array is null then also sorted
        *
        * */
        Sortedornot obj = new Sortedornot();
        int[] array ={1,2,3,4,5,6};
        System.out.println("Is array sorted? :"+ obj.isSorted(array));

    }
}
