// number of digits in an integer

import java.util.*;
public class Question16 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        while(n!=0){
            n = n / 10;
            count++;
        }
        System.out.println("The number of digits are: "+count);
        sc.close();

    }
}
