import java.util.*; 
import java.util.stream.*;

public class Practice {
       public static void main(String args[])
       {
          List<Integer> numbers = Arrays.asList(10,20,30,40,50);
          List<String> names = Arrays.asList("palak","vidhi","harmi","teju");

          // print even numbers
          List<Integer> evenNumbers = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
          System.out.println(evenNumbers);

          // print names with length greater than 4
          List<String> longNames = names.stream().filter(n -> n.length() > 4).collect(Collectors.toList());
          System.out.println(longNames);

          // print name starting from p
          List<String> namesStartingWithP = names.stream().filter(n -> n.startsWith("p")).collect(Collectors.toList());
          System.out.println(namesStartingWithP);
       }
}
