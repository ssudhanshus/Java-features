package multithreading.main;
import multithreading.*;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

public class PrintAbc {

    public  static  void main(String args[]){

        AbcPrinter printer = new AbcPrinter();

        char threadValue[] = {'A', 'B', 'C'};

        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for(int i = 0; i <= 9; i++){

             final int finalI = i;

             executorService.submit(()-> {
                 try {
                     printer.printAbc(finalI % 3, threadValue[finalI % 3]);
                 } catch (InterruptedException e) {

                 }
             });

        }

        executorService.shutdown();
    }
}
