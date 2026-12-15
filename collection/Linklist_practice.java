import java.util.LinkedList;
import java.util.Collections;
import java.util.Iterator;

public class Linklist_practice {
    
    public static void main(String args[])
    {
        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Original List: " + numbers);

        numbers.addFirst(5); // add first
        numbers.addLast(35); // add last
        
        System.out.println("Updated List: " + numbers);

        numbers.add(2,15); // add at index 2
        System.out.println("After adding 15 at index 2: " + numbers);
        System.out.println("Element at index 2: " + numbers.get(2));
        
        numbers.set(1,15);
        System.out.println("After setting 15 at index 1: " + numbers);

        numbers.remove(2);  

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);


    }
}
