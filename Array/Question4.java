//linear search

import java.util.*;
public class Question4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int flag = 1;
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int x = sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i] == x){
                System.out.println(x+" is found at: "+i);
                flag = 0;
                break;
            }
        }
        if(flag == 1){
            System.out.println(x+" is not found.");
        }
        sc.close();
    }
}
