public class StaticInnerClassDemo {
    static class Inner { void show() { System.out.println("Static nested class"); } }
    public static void main(String[] args) { new Inner().show(); }
}
