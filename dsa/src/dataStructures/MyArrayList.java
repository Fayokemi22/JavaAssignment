package dataStructures;

public class MyArrayList {

    private int size =0;
    public int[] array = new int[size];

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean add(int value) {
        if (size == array.length) {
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
        for (int index = 0; index < size; index++) {
            if (array[index] == value) {
                return true;
            }
        }
        return false;
    }

    public boolean remove(int value) {
        for (int index = 0; index < size; index++) {
            if (array[index] == value) {
                for (int i = index; i < size - 1; i++) {
                    array[i] = array[i + 1];
                }
                size--;
                return true;
            }
        }
        return false;
    }
}





























































































































//import java.util.ArrayList;
//
//public class dataStructures.MyArrayList {
//    public int [] array;
//    private int size;
//
//    public dataStructures.MyArrayList(){
//        array = new int[12];
//        size = 0;
//    }
//    public boolean isEmpty(){
//    if(size == 0){
//        return true;
//    }
//    return false;
//
//     }
//     public boolean add(int value){
//        if(size == array.length-1){
//            return false;
//        }
//        array[size] = value;
//        size++;
//        return true;
//      }
//      public int getSize(){
//        int counter = 0;
//        for(int index = 0; index< array.length; index++){
//            if(array[index] != 0){
//                counter++;
//              }
//        }
//        return counter;
//      }
//      public boolean contains(int value){
//        for(int index = 0; index< array.length; index++){
//            if(array[index] == value){
//                return true;
//            }
//        }
//        return false;
//      }
//      public boolean remove(int value){
//        for(int index = 0; index< array.length; index++){
//            if(array[index] == value){
//                array[index] = 0;
//                return true;
//            }
//        }
//
//         return false;
//      }
//
//public static void main(String[] args) {
//        int [] array = new int [10];
//    System.out.println(array.length);
//}
//
//    }
//
