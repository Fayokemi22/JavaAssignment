import java.util.ArrayList;
import java.util.List;

//public class Generic {
//    public static void main(String[] args) {
//   List<String> name = new ArrayList();
//   name.add("Gift");
//   name.add("Bolu");
//   name.add("Lucci");
//   for(int count=0;count<name.size();count++){
//       System.out.println(name.get(count));
//   }
//    }
//}
public class Generic {
    public static void main(String[] args) {
        List<Double> numbers = new ArrayList<>();
        numbers.add(2.5);
        numbers.add(4.0);
        numbers.add(1.5);

        Double totalPrice = 0.0;
        for (Double number : numbers) {
            totalPrice += number;
        }
        System.out.println("Total price is " + totalPrice);
    }
}


