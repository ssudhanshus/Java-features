package multithreading.main;
import multithreading.*;

public class PrintEvenOdd {

    public  static void main(String args[]){

        EvenOddPrinter printer = new EvenOddPrinter();

        Thread t1 = new Thread(() -> {

            try{
                printer.evenPrint();

            } catch (InterruptedException e){

            }

        }, "Even");

        Thread t2 = new Thread(() -> {

            try{
                printer.oddPrint();

            } catch (InterruptedException e){

            }

        }, "Odd");

        t1.start();
        t2.start();


    }
}
