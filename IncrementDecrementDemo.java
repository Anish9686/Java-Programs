public class IncrementDecrementDemo {
    public static void main(String[] args) {
        
        // --- 1. POSTFIX DEMONSTRATION ---
        System.out.println("=== Postfix (x++) ===");
        int a = 5;
        System.out.println("Initial a: " + a);          // 5
        System.out.println("During a++: " + (a++));      // Prints 5 (uses current value, then increments)
        System.out.println("After a++: " + a);           // Prints 6 (value is now updated)

        System.out.println();

        // --- 2. PREFIX DEMONSTRATION ---
        System.out.println("=== Prefix (++x) ===");
        int b = 5;
        System.out.println("Initial b: " + b);          // 5
        System.out.println("During ++b: " + (++b));      // Prints 6 (increments first, then prints)
        System.out.println("After ++b: " + b);           // Prints 6

        System.out.println();

        // --- 3. DECREMENT DEMONSTRATION ---
        System.out.println("=== Decrement (x-- vs --x) ===");
        int count = 10;
        
        System.out.println("Postfix decrement (count--): " + (count--)); // Prints 10 (count becomes 9)
        System.out.println("Prefix decrement (--count):  " + (--count)); // Decrements to 8 first, prints 8
    }
}