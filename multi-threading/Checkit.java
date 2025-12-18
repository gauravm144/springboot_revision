public class Checkit extends Thread{
    
@Override
    public void run() {
        System.out.println("Running");
        try {
            Thread.sleep(2000);
        } 
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }

public static void main(String[] args) throws InterruptedException {
    Checkit checkit=new Checkit();
    System.out.println(checkit.getState());
    checkit.start();
    Thread.sleep(100);
    System.out.println(checkit.getState()); 
    checkit.join();
}
}
