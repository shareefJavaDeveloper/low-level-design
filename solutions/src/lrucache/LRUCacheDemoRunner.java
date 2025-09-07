package lrucache;

public class LRUCacheDemoRunner {

    public static void run() {

        LRUCache<Integer, String> lru = new LRUCache<>(3);

        lru.put(1,"Munneer");
        lru.put(2,"shanti");
        lru.put(3,"maruthi");
        lru.get(1);
        lru.put(4,"shruthi");
        lru.get(3);
        lru.put(5,"laxmi");


        String str = lru.get(2); // expected null
        System.out.printf("Already removed the element 2 from LRU - %s\n", str);
        System.out.println("is 1 present:" + lru.get(1));
    }

}
