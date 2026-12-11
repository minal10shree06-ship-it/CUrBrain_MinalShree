import java.util.Scanner;
public class Q29
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the target string: ");
        String target = sc.nextLine();
        System.out.print("Enter the stream string: ");
        String stream = sc.nextLine();
        int i = 0;
        int j = 0;
        while (i < target.length() && j < stream.length())
        {
            if (target.charAt(i) == stream.charAt(j))
            {
                i++;
            }
            j++;
        }
        if (i == target.length())
        {
            System.out.println("true");
        }
        else
        {
            System.out.println("false");
        }
        sc.close();
    }
}