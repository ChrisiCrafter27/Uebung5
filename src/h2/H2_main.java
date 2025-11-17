package h2;

//import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int n = 0;
        int digits = 0;
        int[] a = new int[9];

        digits = 0;
        for(int i = a.length - 1; i >= 0 && n > 0; i--) {
            digits++;
            a[i] = n % 10;
            n /= 10;
        }
        if(digits == 0) digits = 1;

        //System.out.println("digits: " + digits);
        //System.out.println("a: " + Arrays.toString(a));
    }
}
