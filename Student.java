public class Student {
    int studetnID;
    String name;
    int[] marks;

    Student(int s, String n) {
        studetnID = s;
        name = n;
        this.marks = new int[5];

        for(int i = 0; i < 5; i++)
            this.marks[i] = -1;
    }

    public void addMarks(int[] marks) {
        if(marks == null) {
            System.out.println("error: no marks entered yet");
            return;
        }

        for(int i = 0; i < 5; i++) {
            if(marks[i] < 0 && marks[i] > 100) {
                System.out.println("invalid marks");
                return;
            }
        }

        this.marks = marks.clone();


        
    }

    double calculateAverage() {
        if(marks == null) {
            System.out.println("no marks entered");
            return 0.0;
        }

        int sum = 0;

        for(int i: marks) 
            sum += i;

        double average = sum / 5;
        return average;
    }

    int getHighestMark() {
        if(marks == null) {
            System.out.println("no marks entered");
            return -1;
        }

        int highest = marks[0];
        for(int i: marks) {
            if(marks[i] > highest)
                highest = marks[i];
        }

        return highest;

    }

    int getLowestMark() {
        if(marks == null) {
            System.out.println("no marks entered");
            return -1;
        }

        int lowest = marks[0];
        for(int i: marks) {
            if(marks[i] < lowest)
                lowest = marks[i];
        }
    return lowest;
    }

    void getGrade() {
        if(marks == null) {
            System.out.println("no marks entered");
            return;
        }

    calculateAverage();

        if(average >= 90) {
            System.out.println("A");
            System.out.println("4");
            return;
        }

        else if(average >= 80) {
            System.out.println("B");
            System.out.println("3.25");
            return;
        }

        else if(average >= 70) {
            System.out.println("C");
            System.out.println("2");
            return;
        }

      else if(average >= 60) {
            System.out.println("D");
            System.out.println("1.75");
            return;
        }

        else {
            System.out.println("F");
            System.out.println("0");
            return;
        }

    }

    void displayReport() {
        getHighestMark();
        getLowestMark();
        getGrade();
        System.out.println("highest mark: " + highest);
        System.out.println("lowest mark: " + lowest);
        System.out.println("average mark: " + average);
        getGrade();

    
    }

public static void main(String[] args) {
    Student student = new Student(38, "anika");
    student.addMarks(new int[]{85, 90, 78, 92, 88});
    student.displayReport();
}
}