package multithreading;

public class EvenOddPrinter {

    private int counter = 0;
    private final int max = 9;

    public synchronized void evenPrint() throws InterruptedException{

        while(counter <= max){

            if(counter % 2 == 1)
                wait();
            else {
                System.out.println(Thread.currentThread().getName() + " " + counter++);
                notify();
            }
        }
    }

    public synchronized void oddPrint() throws InterruptedException{

        while(counter <= max){

            if(counter % 2 == 0)
                wait();
            else {
                System.out.println(Thread.currentThread().getName() + " " + counter++);
                notify();
            }
        }
    }
}
