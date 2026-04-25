import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException  {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    Counter counter = new Counter();
    Thread t1 = new Thread(new CounterTask(counter), "first");
    Thread t2 = new Thread(new CounterTask(counter), "second");
    Thread t3 = new Thread(new CounterTask(counter), "third");
    t1.start();
    t2.start();
    t3.start();

    t1.join();
    t2.join();
    t3.join();

        System.out.println("Final counter value: " + counter.getCounter());

    }
}