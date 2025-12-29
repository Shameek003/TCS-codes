// Sum of N Numbers

import java.util.*;
public class Question6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i=0;i<=n;i++){
            sum+=i;
        }
        System.out.println("The sum of the numbers are: "+sum);
        sc.close();
    }
}
