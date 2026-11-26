public class InnerClassDemo {
    private String message="Hello from outer class";
    class Inner { void show() { System.out.println(message); } }
    public static void main(String[] args) { InnerClassDemo outer=new InnerClassDemo(); outer.new Inner().show(); }
}
