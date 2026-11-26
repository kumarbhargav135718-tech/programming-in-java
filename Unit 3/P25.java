public class MultipleCatchBlock {
    public static void main(String[] args) {
        try { int[] a={10,20}; System.out.println(a[5]); int x=10/0; }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("Invalid array index"); }
        catch (ArithmeticException e) { System.out.println("Division by zero"); }
        catch (Exception e) { System.out.println("Other error"); }
    }
}
