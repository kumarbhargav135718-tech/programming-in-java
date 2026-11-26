class MyTask implements Runnable {
    public void run() { for(int i=1;i<=5;i++) System.out.println(Thread.currentThread().getName()+" : "+i); }
}
public class RunnableThreadDemo {
    public static void main(String[] args) { Thread t=new Thread(new MyTask(),"RunnableThread"); t.start(); }
}
