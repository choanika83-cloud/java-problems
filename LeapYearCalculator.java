
public class LeapYearCalculator {
    public static void main(String args[])
    {
        int year = 4;

        if(year % 100 == 0 || ((year % 4 == 0) && (year % 100) != 0))
            System.out.println("yes");

        else
            System.out.println("no");
    }
}