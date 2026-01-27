package Collections;

public class LRUImpl {

    public static void main (String args[]){

        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 1);
        cache.put(3, 1);
    }
}
