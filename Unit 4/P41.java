public class ThreadNamePriority {
    public static void main(String[] args) {
        Thread t=Thread.currentThread();
        t.setName("MainWorker"); t.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Name: "+t.getName());
        System.out.println("Priority: "+t.getPriority());
    }
}
