package dataStructures;

public class MyOwnSet {
    public int[] array;
    private int size;

    public MyOwnSet() {
        array = new int[12];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean add(int value) {
        for (int count = 0; count < size; count++) {
            if (array[count] == value) {
                return false;
            }
        }


        if (size >= array.length) {
            return false;
        }

        array[size] = value;
        size++;
        return true;
    }

    public int getSize() {
        return size;
    }
    public boolean contains(int value) {
        for (int count = 0; count < size; count++) {
            if (array[count] == value) {
                return true;
            }
        }
        return false;
    }
}

