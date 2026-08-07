public class Sample {
    static int x=10;
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
class Sample2 {
    void display() {
        Sample.x=20;
                System.out.println("This is Sample2 class.");
    }
}
