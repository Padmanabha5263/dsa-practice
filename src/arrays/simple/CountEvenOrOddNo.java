package arrays.simple;
/*
* Count Even and Odd Numbers
* Count how many even numbers and how many odd numbers exist in the array.
* */
public class CountEvenOrOddNo {
    public static void main(String[] args) {
        int[] numbers={1, 2, 3, 4, 5, 6, 8};
        int even=0, odd=0;
        for(int val: numbers){
            if(val%2==0){
                even+=1;
            }
            else{
                odd+=1;
            }
        }
        System.out.println("Total odd number present in the array is: "+odd);
        System.out.println("Total even number present in the array is: "+even);
    }
}
