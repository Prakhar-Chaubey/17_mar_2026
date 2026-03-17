import java.util.Scanner;

public class OddEvenArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array :");
        int n = sc.nextInt();
        int arr[];
        arr = new int[n];
        int even=0;
        int odd=0;
        System.out.println("Enter "+n+" elements of the array :");
        for(int j=0;j<n;j++){
            arr[j]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            if(arr[i]%2==0)
            {
                ++even;
            }
            else{
                ++odd;
            }
        }
        System.out.println("Even : "+even);
        System.out.println("Odd : "+odd);
    }
}
