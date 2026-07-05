public class Problem_3_1 {
    public static void main(String[] args) {
    int[] arr = {2, 3, 4};
    int sum = 0;
    for(int i = 0; i < arr.length; i++)
    {
        sum += arr[i];
    }

    double avg = sum / arr.length;
    System.out.println(avg); 

    }
}