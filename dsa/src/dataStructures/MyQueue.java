package dataStructures;

import java.util.ArrayList;

public class MyQueue {
    public ArrayList<Integer> queue;
    private int size;
//    private int front;
//    private int rear;

    public MyQueue() {
        queue = new ArrayList<>();
        size = queue.size();
    }

    public int getSize() {
        size = queue.size();
        return size;
    }

    public boolean isEmpty() {

        return queue.size() == 0;
    }

    public boolean isAdd(int item) {
        queue.add(item);
        return true;

    }

    public void isRemove(int item) {
        if (!isEmpty()) {
            queue.remove(0);
        }
    }

    public int peek() {
        if (!isEmpty()) {
            return queue.get(0);
        }

        return -1;
    }
}