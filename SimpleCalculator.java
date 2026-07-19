import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String args[])
    {
        double result;
        Scanner scanner = new Scanner(System.in);
          char Input3 = scanner.next().charAt(0);
          int Input1 = scanner.nextInt();
          int Input2 = scanner.nextInt();
          
          if(Input3 == '+') {
            result = Input1 + Input2;
            System.out.println(result);
          }

         else if(Input3 == '-') {
            result = Input1 - Input2;
            System.out.println(result);
          }

         else if(Input3 == '*') {
            result = Input1 * Input2;
            System.out.println(result);
          }

        else if(Input3 == '/') {
            result = Input1 / Input2;
            System.out.println(result);
          }
            

        
    
    }
}