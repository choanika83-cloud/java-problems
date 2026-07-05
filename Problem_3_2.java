public class Problem_3_2 {
    public static void main(String[] args) {
        double grade = 3.8;
        boolean completedSemester = true;

        if (completedSemester) {
            if (grade >= 3.5) {
                System.out.println("Medal awarded");
            } else {
                System.out.println("No medal: Grade requirement not met.");
            }
        } else {
            System.out.println("No medal: Semester not completed.");
        }
    }
}