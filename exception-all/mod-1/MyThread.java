public class MyThread extends Thread{
    public MyThread(String name){
        super(name);
    }
    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()){
            System.out.println("name -> "+Thread.currentThread().getName());
             try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(Thread.currentThread().getName()+" interrupted ");
            }

        }
    }
public static void main(String[] args) {
    MyThread t1=new MyThread("Thread 1");
    MyThread t2=new MyThread("Thread 2");
    t2.setDaemon(true);
    t1.start();
    t2.start();
    try{
    Thread.sleep(4000);
    }
    catch(InterruptedException ex){

    }
    t1.interrupt();
    
}
}
