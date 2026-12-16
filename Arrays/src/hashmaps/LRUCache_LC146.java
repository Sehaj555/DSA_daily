package hashmaps;
import java.util.*;

public class LRUCache_LC146 {
	
	class Node{
        int key;
        int value;
        
        Node prev;
        Node next;
        Node(int key, int value){
            this.key=key;
            this.value=value;

        }
    }
    
    int capacity;
    HashMap<Integer, Node> map;

    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(0,0);
        tail=new Node(0,0);

        map=new HashMap<>();

        head.next=tail;
        tail.prev=head;
        head.prev=null;
        tail.next=null;
    }

    public void remove(Node node){

        // preserving the previous and next node to the node which we want to remove
        Node before=node.prev;
        Node after=node.next;

        before.next=after;
        after.prev=before;

    }

    public void insertAtFront(Node node){

        Node first=head.next;
        // connecting head to node
        head.next=node;
        node.prev=head;

        // connecting first to node;
        node.next=first;
        first.prev=node;

    }
    
    public int get(int key) {
        
        // if map doesnt contain key return -1;
        // otherwise get the key's corresponsing node and store it.
        // remove the node and insert it at front since its mru now
        // then return node.val;

        if(!map.containsKey(key)) return -1;
        Node node=map.get(key);
        remove(node);
        insertAtFront(node);
        return node.value;


    }
    
    public void put(int key, int value) {
        
        if(map.containsKey(key)){
            
            Node node=map.get(key);
            node.value=value;
            remove(node);
            insertAtFront(node);

        } else {

            Node node=new Node(key, value);
            map.put(key, node);
            insertAtFront(node);
            if(map.size()>capacity){
                Node lru=tail.prev;
                remove(lru);
                map.remove(lru.key);
            }

        }

    }

}
