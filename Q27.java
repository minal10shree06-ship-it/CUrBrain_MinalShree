import java.util.Scanner;
public class Q27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of books: ");
        int n = sc.nextInt();
        int prices[] = new int[n];
        System.out.println("Enter book prices in sorted order:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        System.out.print("Enter the budget: ");
        int budget = sc.nextInt();
        int left = 0;
        int right = n - 1;
        boolean found = false;
        while (left < right) {
            int sum = prices[left] + prices[right];
            if (sum == budget) {
                found = true;
                break;
            }
            else if (sum < budget) {
                left++;
            }
            else
 {
                right--;
            }
        }
        System.out.println(found);
        sc.close();
    }
}