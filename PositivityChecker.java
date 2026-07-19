import java.util.Scanner;
public class PositivityChecker {
    public static void main(String args[])
    {
        int input;
        Scanner scanner = new Scanner(System.in);
         input = scanner.nextInt();
        
        if(input == 0 )
        System.out.println("neither positive nor negative");

        else if(input > 0)
          System.out.println("positive");

        else
            System.out.println("negative");  
    }
}