public class Main {
    public static void main(String[] args) {
        System.out.println("--- Tabliczka Mnożenia ---");

        
        System.out.print("    ");
        for(int k=1; k<=10; k++) System.out.printf("%4d", k);
        System.out.println("\n    " + "----".repeat(10));

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%2d |", i); 
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}