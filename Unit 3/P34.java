class Outer {
    interface Message { void show(); }
}
public class NestedInterfaceDemo implements Outer.Message {
    public void show() { System.out.println("Nested interface implemented"); }
    public static void main(String[] args) { new NestedInterfaceDemo().show(); }
}
