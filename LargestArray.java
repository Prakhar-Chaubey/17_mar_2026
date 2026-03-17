import java.util.*;
public class LargestArray {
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
        int max = arr[0];

        for(int j =0;j<n;j++)
        {
            if(max<arr[j])
            {
                max=arr[j];
            }
        }
        System.out.println("Largest array is : "+max);
    }
}
