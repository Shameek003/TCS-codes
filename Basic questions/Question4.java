// Positive / Negative / Zero

import java.util.*;
public class Question4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Float num = sc.nextFloat();
        if(num > 0){
            System.out.println(+num+" is a posive number.");
        }
        else if(num < 0){
            System.out.println(+num+" is a negative number.");
        }
        else{
            System.out.println("The number is zero.");
        }
        sc.close();
    }
}
