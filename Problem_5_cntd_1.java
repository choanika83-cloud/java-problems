class Library {
    String title;
    String author;

    Library(String t) {
        title = t;
    }

    Library(String t, String a) {
        title = t;
        author = a;
    }
}

public class Problem_5_cntd_1 {
    public static void main(String[] args) {
    Library l = new Library("ditiyo manob");
    Library b = new Library("ditiyo manob", "humayun ahmed");
    }
}