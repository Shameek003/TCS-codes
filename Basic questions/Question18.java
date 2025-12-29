// GCD

import java.util.*;
public class Question18 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int gcd= 1;
        for(int i=1;i<=n1 && i<=n2;i++){
            if(n1%i == 0 && n2%i == 0){
                gcd = i;
            }
        }
        System.out.println("the GCD of "+n1+" and "+n2+" is: "+gcd);
        sc.close();

    }   
}
