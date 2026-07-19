public class TriangleArea {
    public static void main(String args[])
    {
        double a = 3;
        double b = 3;
        double c = 3;
        double s = (a + b + c) / 3;
        
        double  area = Math.sqrt(s * (s - a) * (s - b) * (s - c)) / 3;
        System.out.println(area);
    }
}