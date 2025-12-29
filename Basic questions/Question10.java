// Armstrong Number

import java.util.*;
public class Question10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int original = num;
        int ans = 0;
        while(num>0){
            int lastDigit = num % 10;
            ans = ans + lastDigit*lastDigit*lastDigit;
            num = num/10;
        }
        if(original == ans){
            System.out.println(+original+" is an Armstrong number.");
        }
        else{
            System.out.println(+original+" is not an Armstrong number.");
        }
        sc.close();
    }
}
