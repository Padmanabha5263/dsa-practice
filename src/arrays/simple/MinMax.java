package arrays.simple;
/*
* Find Maximum and Minimum
* Find both the largest and smallest numbers in an array in a single pass.
* */
public class MinMax {
    public static void main(String[] args) {
        int[] numbers = {15, 3, 27, 8, 12, 100};
        int max=numbers[0], min=numbers[0];
        for(int val: numbers){
            if(val>max){
                max=val;
            }
            if(val<min){
                min =val;
            }
        }
        System.out.println("Maximum number is: "+max);
        System.out.println("Minimum number is: "+min);
    }
}
