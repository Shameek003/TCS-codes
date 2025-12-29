// Reverse a Number

import java.util.*;
public class Question8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int original = num;//saving the original number before it enters the loop.
        int ans = 0;
        while(num>0){
            int lastDigit = num % 10; //to get the last digit(123 % 10 = 3)
            ans = ans*10 + lastDigit; //initially the answer is zero. Multiply by 10 and then add the last digit.(0*10 + 3= 3.. we got our first digit of the reverse number.)
            num = num /10; //to reduce the number(123 /10 = 12. the numbwer is reduced)
        }
        System.out.println("The reverse of "+original+" is: "+ans);
        sc.close();
    }
}
