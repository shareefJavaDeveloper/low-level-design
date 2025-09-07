package lrucache;

import java.util.HashMap;
import java.util.Map;

public class LRUCache<K, V> {

    int capacity;
    Map<K, Node<K, V>> map;
    DoubleLinkedList<K, V> dll;

    public LRUCache(int capacity){
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.dll = new DoubleLinkedList<>();
    }

    public synchronized void put(K key, V value){
        if(map.containsKey(key)){
            Node<K, V> node = map.get(key);
            node.value = value;
            dll.moveToFirst(node);
        }
        else{
            Node<K, V> newNode = new Node<>(key, value);
            if(capacity == map.size()){
                Node<K, V> node = dll.removeLast();
                if(node!=null) map.remove(node.key);
            }
            dll.addFirst(newNode);
            map.put(key, newNode);
        }
    }

    public synchronized V get(K key){
        if(!map.containsKey(key)) return null;
        else{
            Node<K, V> node = map.get(key);
            dll.moveToFirst(node);

            return node.value;
        }
    }

    public synchronized void remove(K key){
        if(!map.containsKey(key)) return;
        Node<K, V> node = map.get(key);
        dll.remove(node);
        map.remove(key);
    }

}
