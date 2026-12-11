import java.util.Scanner;
public class Q28
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the drone path: ");
        String log = sc.nextLine();
        int left = 0;
        int right = log.length() - 1;
        boolean valid = true;
        while (left < right)
        {
            while (left < right &&
                  log.charAt(left) != 'N' &&
                  log.charAt(left) != 'S' &&
                  log.charAt(left) != 'E' &&
                  log.charAt(left) != 'W')
            {
                left++;
            }
            while (left < right &&
                  log.charAt(right) != 'N' &&
                  log.charAt(right) != 'S' &&
                  log.charAt(right) != 'E' &&
                  log.charAt(right) != 'W')
            {
                right--;
            }
            if (left < right)
            {
                if (log.charAt(left) != log.charAt(right))
                {
                    valid = false;
                    break;
                }
                left++;
                right--;
            }
        }
        System.out.println(valid);
        sc.close();
    }
}