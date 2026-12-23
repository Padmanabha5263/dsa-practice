package arrays.simple;

public class Simpleoperation {
    public static void main(String[] args) {

        /* creating the array */
        int[] numbers = {10, 20, 30, 40, 50, 60};

        /* Reading perticular element from the array */
        System.out.println("Accessing the element by index number[0]= "+numbers[0]);

        /* traversing the array */
        System.out.print("Traversing the array ");
        for(int val:numbers){
            System.out.print(val+" ");
        }

        System.out.print("Deleting the array element");

    }
}
