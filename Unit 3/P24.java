public class FinallyBlockDemo {
    public static void main(String[] args) {
        try { System.out.println("Inside try block"); }
        catch (Exception e) { System.out.println(e); }
        finally { System.out.println("Finally block always executes"); }
    }
}
