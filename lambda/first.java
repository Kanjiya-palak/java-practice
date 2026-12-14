interface calculator {
    int calculate(int a,int b);
}
public class  first {
    public static void main(String[] args)
    {
        calculator c = (a,b) -> a+b;
        int result = c.calculate(10,20);
        System.out.println("Sum = " + result);
    }
}