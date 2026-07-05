public class Problem_cntd_3_4 {
    public static int findFibbonacci(int n) {
        if(n <= 1)
            return n;

        return findFibbonacci(n - 1) + findFibbonacci(n - 2);
    }
    public static void main(String[] args) {
        int n = 12;

        for(int i = 0; i < n; i++)
        {
            System.out.print(findFibbonacci(i));

            if(i < n - 1)
                System.out.print(", ");
        }
    }
}