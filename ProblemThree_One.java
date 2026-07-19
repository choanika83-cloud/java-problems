public class ProblemThree_One {
    public static void main(String args[]) {
        int[] numbers = {2, 4, 3};
        int odd = 0;
        int even = 0;

        for(int i: numbers)
        {
            if((i % 2) == 0)
                even++;
                
            else
                odd++;
        }

        System.out.println("total odd numbers: " + odd);
        System.out.println("total even numbers: " + even);
    }
}