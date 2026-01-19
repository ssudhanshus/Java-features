package multithreading;

public class AbcPrinter {

    private int counter = 0;
    private final int max = 9;

    public synchronized void printAbc(int id, char value) throws InterruptedException{

        while(counter <= max){
            while(counter % 3 != id)
                wait();

            System.out.print(value);
            counter++;
            notifyAll();
        }
    }
}
