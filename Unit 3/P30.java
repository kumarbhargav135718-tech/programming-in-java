public class ExceptionChaining {
    public static void main(String[] args) {
        try {
            try { throw new NumberFormatException("Invalid number"); }
            catch (NumberFormatException e) { throw new IllegalArgumentException("Input processing failed", e); }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println("Cause: "+e.getCause());
        }
    }
}
