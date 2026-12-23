package arrays.simple;

/*
* Calculate the sum and average of all elements in an integer array.
* */

public class SumAvg {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40};

        /* calculate the sum and avg of the array elements */
        int sum =0;

        for(int val:numbers){
            sum+=val;
        }
        System.out.println("Total Sum of the array elements is : "+sum);
        System.out.println("Avg :  "+sum/numbers.length);
    }
}
