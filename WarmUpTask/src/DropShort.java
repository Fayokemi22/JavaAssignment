// 1. dropShort(words, min)    Remove every word shorter than min from a List<String>. You must use an iterator

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class DropShort {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>();
        words.add("words");
        words.add("min");
        words.add("maximum");

        Iterator<String> iterator = words.iterator();
        while (iterator.hasNext()) {
            String word = iterator.next();

            if (word.length() < 4) {
                iterator.remove();
            }
        }

        System.out.println(words);
    }
}