public class LocalInnerClassDemo {
    void display() {
        class Local { void show() { System.out.println("Local inner class"); } }
        new Local().show();
    }
    public static void main(String[] args) { new LocalInnerClassDemo().display(); }
}
