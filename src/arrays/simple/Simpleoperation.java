package arrays.simple;
/*
* Create, Read, Update, Delete operation on arrays
*
* */
public class Simpleoperation {
    public static void main(String[] args) {

        /* creating the array then add values later*/
        int[] numvar = new int[5];
        numvar[0]=10;
        numvar[1]=12;
        numvar[2]=14;
        numvar[3]=16;
        numvar[4]=18;



        /* creating the array if you know directly how many values we have follow below way of creating the array*/
        int[] numbers = {10, 20, 30, 40, 50, 60};

        /* display lenght/size of the array */
        System.out.println("array size= "+numbers.length);


        /* Reading particular element from the array */
        System.out.println("Accessing the element by index number[0]= "+numbers[0]);

        /* Updating particular element in the array */
        numbers[0] = 50;
        System.out.println("number[0] value after updating= "+numbers[0]);

        /* traversing the array */
        System.out.print("Traversing the array ");
        for(int val:numbers){
            System.out.print(val+" ");
        }

        System.out.print("Deleting the array element");

    }
}
