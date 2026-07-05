public class Problem_cntd_3_3 {
    public static void main(String[] args) {
        int[] arr = {3, 3, 2};
        int[] reversedArray = new int[arr.length];

        for(int i = 0; i < arr.length; i++)
        {
            reversedArray[i] = arr[arr.length - 1 -i];
        }

        for(int i = 0; i < reversedArray.length; i++)
            System.out.print(" " + reversedArray[i]);
    }
}