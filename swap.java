public class Swap {
   public static void main(String args[]) {
    int a = 4;
    int b = 5;

    a = a ^ b;
    b = b ^ a;
    a = b ^ a;
    System.out.println(a);
    System.out.println(b);
   } 
}