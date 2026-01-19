package multithreading;

import java.util.LinkedList;

public class ProducerAndConsumer {

    private LinkedList<Integer> list = new LinkedList<>();
    private int capacity;

    public ProducerAndConsumer(int capacity){
        this.capacity = capacity;
    }

    public synchronized void produce(int value) throws InterruptedException{

        while (list.size() == capacity){
            System.out.println("Capacity is full, producer is waiting... ");
            wait();
        }

        list.add(value);
        System.out.println("Added value to list, producer added : " + value);
        notifyAll();
    }

    public synchronized void consume() throws InterruptedException{

        while (list.isEmpty()){
            System.out.println("Capacity is 0, consumer is waiting... ");
            wait();
        }

        int x = list.removeFirst();
        System.out.println("consumed : " + x);
        notifyAll();
    }

}
