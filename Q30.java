import java.util.Scanner;
public class Q30
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int nums[] = new int[n];
        System.out.println("Enter array elements in sorted order:");
        for (int i = 0; i < n; i++)
        {
            nums[i] = sc.nextInt();
        }
        int result[] = new int[n];
        int left = 0;
        int right = n - 1;
        int index = n - 1;
        while (left <= right)
        {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare > rightSquare)
            {
                result[index] = leftSquare;
                left++;
            }
            else
            {
                result[index] = rightSquare;
                right--;
            }
            index--;
        }
        System.out.println("Sorted squares:");
        for (int i = 0; i < n; i++)
        {
            System.out.print(result[i] + " ");
        }
        sc.close();
    }
}