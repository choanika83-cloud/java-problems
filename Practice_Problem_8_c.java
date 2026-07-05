class CgpaCalculator {
    public static double getGredePoint(int marks) {
        if(marks >= 80) return 4.00;
        else if(marks >= 75) return 3.75;
        else if(marks >= 70) return 3.50;
        else if(marks >= 65) return 3.00;
        else if(marks >= 60) return 2.75;
        else if(marks >= 55) return 2.50;
        else if(marks >= 50) return 2.25;
        else if(marks >= 40) return 2.00;
        else return 0.00;
    }

    public static void calculateGpa(int[][] marks, int[] credit) {
        int numStudents = marks.length;
        int numSubject = marks[0].length;

        double[] cgpa = new double[numStudents];

        for(int i = 0; i < numStudents; i++) {
            double sumGradePOintCredit = 0;
            int sumCredit = 0;
            System.out.println("Student " + i + ":");

            for(int j = 0; j < numStudents; j++) {
                double gradePoint = getGredePoint(marks[i][j]);
                sumGradePOintCredit += gradePoint * credit[j];
                sumCredit += credit[j];

                cgpa[i] = sumGradePOintCredit / sumCredit;
                System.out.println("cgpa: %.2f" + cgpa[i]);


            }
        }
    }


}

public class Practice_Problem_8_c {
    public static void main(String[] args) {
    int[][] studentMarks = {
            {85, 92, 78, 88, 95},    
            {90, 87, 92, 85, 89},    
            {75, 80, 70, 82, 88},    
            {95, 93, 91, 94, 96},    
            {60, 65, 70, 68, 72}     
        };

        int[] subjectCredits = {3, 4, 3, 4, 2};

        calculateGpa(studentMarks, subjectCredits);
    }
}