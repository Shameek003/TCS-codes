// Prime No

import java.util.*;
public class Question11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean isPrime = true;
        if(num==0 || num==1){
            System.out.println("The number is not a prime number.");
        }
        int MiddleNumber = num/2;
        for(int i=2;i<=MiddleNumber;i++){
            if(num % i ==0){
                System.out.println(num+" is not a prime number.");
                isPrime=false;
                break;
            }
        }
        if(isPrime == true){
            System.out.println(num+" is a prime number.");
        }
        sc.close();
    }
}
