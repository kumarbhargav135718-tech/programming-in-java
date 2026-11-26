public class ExceptionPropagation {
    static void third() { int x=10/0; }
    static void second() { third(); }
    static void first() { second(); }
    public static void main(String[] args) {
        try { first(); } catch (ArithmeticException e) { System.out.println("Caught in main: "+e); }
    }
}
