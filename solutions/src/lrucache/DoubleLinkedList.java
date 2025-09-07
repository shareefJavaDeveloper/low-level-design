package lrucache;

public class DoubleLinkedList<K, V> {

    Node<K, V> head;
    Node<K, V> tail;

    public DoubleLinkedList() {
        head = new Node<>(null, null);
        tail = new Node<>(null, null);
        head.next = tail;
        tail.prev = head;
    }

    public synchronized void addFirst(Node<K, V> node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public synchronized void remove(Node<K, V> node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public synchronized void moveToFirst(Node<K, V> node){
        remove(node);
        addFirst(node);
    }

    public synchronized Node<K, V> removeLast(){
        if(tail.prev == head) return null;
        else{
            Node<K, V> node = tail.prev;
            remove(node);
            return node;
        }
    }


}
