package multithreading.main;
import multithreading.*;

public class ProducerConsumer {

    public static void main(String args[]){

        ProducerAndConsumer buffer = new ProducerAndConsumer(10);

        Thread t1 = new Thread(() -> {

            for(int i = 0; i < 12; i++){

                try{
                    buffer.produce(i);
                } catch (InterruptedException e){

                }
            }
        });

        Thread t2 = new Thread(() -> {

            for(int i = 0; i < 12; i++){

                try{
                    buffer.consume();
                } catch (InterruptedException e){

                }
            }
        });

        t1.start();
        t2.start();

        // SQL advance query
    }
}
