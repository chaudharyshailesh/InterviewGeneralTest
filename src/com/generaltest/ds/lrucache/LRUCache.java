package com.generaltest.ds.lrucache;

import java.util.HashMap;
import java.util.Map;

class LRUCache {
    class Node {
        int key, val;
        Node next;
        Node prev;

        Node(int key, int val){
            this.key=key;
            this.val=val;
            next=prev=null;
        }

    }
    public Node head = new Node(-1,-1);
    public Node tail = new Node(-1,-1); 
    Map<Integer, Node> map = new HashMap<>();
    int limit=0;
    public LRUCache(int capacity) {
        limit = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node ans = map.get(key);
        map.remove(key);
        delNode(ans);
        addNode(ans);
        map.put(key, ans);

        return ans.val;
    }
    
    public void put(int key, int value) {
       Node newNode = new Node(key, value);
       if(map.containsKey(key)){
        Node oldNode = map.get(key);
        delNode(oldNode);
        map.remove(key);
       } else{
       if(map.size()==limit){
        Node oldPrev = tail.prev;
        delNode(oldPrev);
        map.remove(oldPrev.key);
       }
       addNode(newNode);
       map.put(key,newNode);
       }

    }
    public void addNode(Node newNode){
    Node oldNext = head.next;
    head.next = newNode;
    oldNext.prev = newNode;
    newNode.next = oldNext;
    newNode.prev = head;

    }

    public void delNode(Node oldNode){
         Node oldNext = oldNode.next;
         Node oldPrev = oldNode.prev;
        oldNext.prev = oldPrev;
        oldPrev.next = oldNext;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */