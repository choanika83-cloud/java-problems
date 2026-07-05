class Dog {
    String name;
    int age;
    String breed;

    Dog(String n, int a, String b) {
        name = n;
        a = age;
        breed = b;
    }

    void bark() {
        System.out.println("woof woof");
    }

    void spin() {
        System.out.println("the dog is spinning");
    }

   void run() {
        System.out.println("the dog is running");
    }
 
}

public class Problem_5_cntd {
    public static void main(String[] args) {
        Dog d = new Dog("bilai", 2, "Chihuahua");
        d.spin();
        d.run();
    }
}