// Power of a number

import java.util.*;
public class Question15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exponent = sc.nextInt();
        int result = 1;
        for(int i=1;i<=exponent;i++){
            result = result*base;
        }
        System.out.print("The result is: "+result);
        sc.close();
    }
}
