public class Demo1 {

    static void first() {
        second();
    }

    static void second() {
        third();
    }

    static void third() {
        System.out.println("Method Chain");
    }

    public static void main(String[] args) {
        first();
    }

}