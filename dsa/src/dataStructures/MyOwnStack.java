package dataStructures;

public class MyOwnStack {

    public int[] array = new int[20];
    int top = -1;

    public boolean isEmpty() {
        return top== -1;
    }

    public boolean isFull() {
        return top == array.length - 1;
    }

    public String peek() {
        if (isEmpty()) {
            return "Not filled";
        } else {
            return "filled";
        }
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        int value = array[top];
        array[top] = 0;
        top--;
        return value;
    }

    public int push(int item) {
        if (isFull()) {
            throw new RuntimeException("Stack is full");
        }
        top++;
        array[top] = item;
        return item;
    }

    public int search(int item) {
        for (int count = 0; count <= top; count++) {
            if (array[count] == item) {
                return item;
            }
        }
        return 0;
    }
}






























































































































//package MyStack;
//
//public class dataStructures.MyOwnStack {
//
//public int[] array = new int[20];
//
//int size =array.length;
//int top = array[array.length -1];
//
//public boolean isEmpty() {
// return size == 0;
//}
//
//public String  peek() {
//if (array[array.length -1 ] == 0){
// return "Not filled";
//
//}
//else{
//return "filled";
//}
//
//}
//
//public int pop(){
//  array[array.length-1]=0;
//  return top;
// }
//
// public int  push(int item) {
//   for(int count=0; count<array.length; count++) {
//    if(array[count]==0){
//     array[count] = item;
//    }
//    }
//  return item;
//
// }
//
//
//
// public int search(int item){
//    for(int count = 1; count< array.length; count++){
//        if (array[count]== item){
//            return item;
//        }
//
//    }
//return 0;
//}
//
//  }
