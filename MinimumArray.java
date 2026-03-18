import java.util.*;
public class MinimumArray {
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
        int min = arr[0];

        for(int j =0;j<n;j++)
        {
            if(min>arr[j])
            {
                min=arr[j];
            }
        }
        System.out.println("Minimum array is : "+min);
    }
}
