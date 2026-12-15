import java.util.ArrayList;

public class Arraylist_practice{
    public static void main(String args[])
    {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(2,40);
        
        System.out.println(al.get(1));
        al.set(1,30);
        System.out.println(al.get(1));
        System.out.println(al);
        System.out.println(al.size());
        System.out.println(al.contains(10));

        for(int i=0;i<al.size();i++)
        {
            System.out.println(al.get(i)*2);
        }
    }
}

// concurrent hash map
// copy unread array list