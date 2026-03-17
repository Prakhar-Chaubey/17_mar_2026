import java.util.Scanner;

public class ArrayReverse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array :");
        int n = sc.nextInt();
        int arr[];
        arr = new int[n];

        System.out.println("Enter "+n+" elements of the array :");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Reverse of the given "+n+" elements of the array :");
        for(int j=n-1;j>=0;j--)
        {
            System.out.println(arr[j]);
        }
    }
}