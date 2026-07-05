public class Problem_contd_3_2 {
    public static void main(String[] args) {
        int n = 29;
        

        if (n <= 1) {
             System.out.println(n + " is not a prime number");
        
        } else {
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                     System.out.println(n + " is not a prime number");
                    break;    
                
                }
            }
        }

        
           
            System.out.println(n + " is a prime number.");
        
    }
}