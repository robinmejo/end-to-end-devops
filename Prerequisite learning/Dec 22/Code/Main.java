public class Main {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        t1.start();

        MyTask t2=new MyTask();
        Thread thread=new Thread(t2);
        thread.start();
    }
}