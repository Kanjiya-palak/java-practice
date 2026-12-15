import java.util.*;

public class HashMap_practice {
    public static void main(String args[])
    {
        HashMap<Integer,String> students = new HashMap<>();

        //Insertion 
        students.put(1,"Palak");
        students.put(2,"Vidhi");
        students.put(3,"Teju");
        students.put(4,"Harmi");

        //Display
        System.out.println(students);

        //Retrive by key 
        System.out.println(students.get(1));

        //Update value
        students.put(1,"Palak kanjiya");

        //check key and value 
        System.out.println(students.containsKey(2));
        System.out.println(students.containsValue("Teju"));

        //remove entry 
        students.remove(4);

        //Iterate only key 
        for (String value : students.values()) {
            System.out.println(value);
        }
    }
}
