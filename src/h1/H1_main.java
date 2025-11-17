package h1;

//import java.util.Arrays;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray = new int[]{1,2,3,4,5,6,7,8,9,10};
        int[] anotherArray = new int[myArray.length];
        for(int i = 0; i < myArray.length; i++) {
            anotherArray[myArray.length-i-1] = myArray[i];
        }
        //System.out.println(Arrays.toString(myArray) + " --> " + Arrays.toString(anotherArray));
        myArray = anotherArray;
    }
}
