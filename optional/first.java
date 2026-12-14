import java.util.Optional;

public class first {
    public static String findstudent(int id)
    {
        if(id == 1)
        {
            return "palak";
        }
       else if(id == 2)
        {
            return "vidhi";
        }
        return null;

    }
    public static void main(String[] args)
    {
       Optional<String> name1 = Optional.ofNullable(findstudent(1));
       Optional<String> name2 = Optional.ofNullable(findstudent(3));
       System.out.println(name1.orElse("Student not found"));
       System.out.println(name2.orElse("Student not found"));
    }
}
