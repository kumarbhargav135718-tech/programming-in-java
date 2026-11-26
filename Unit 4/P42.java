class Counter {
    synchronized void printNumbers(String name) {
        for(int i=1;i<=5;i++) { System.out.println(name+" "+i); }
    }
}
public class SynchronizedThreads {
    public static void main(String[] args) {
        Counter c=new Counter();
        Thread t1=new Thread(()->c.printNumbers("Thread 1"));
        Thread t2=new Thread(()->c.printNumbers("Thread 2"));
        t1.start(); t2.start();
    }
}
