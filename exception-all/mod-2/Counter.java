public class Counter {
    int count;
    public Counter(){
        count=0;
    }
    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }
}
