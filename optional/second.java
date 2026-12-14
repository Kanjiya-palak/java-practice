import java.util.Optional;

class Employee {
    String name;
    int id;
    int salary;
    Employee(String name,int id,int salary)
    {
        this.name=name;
        this.id = id;
        this.salary = salary;
    }
    Employee()
    {

    }
}
public class second {
    public static void main(String[] args)
    {
        Employee e1 = new Employee("palak",1,10000);
        Employee e2 = new Employee("vidhi",2,20000);
        Employee e3 = new Employee("priya",3,30000);
        Employee e4 = new Employee();
        Optional<Employee> emp1 = Optional.ofNullable(e1);
        Optional<Employee> emp2 = Optional.ofNullable(e2);
        Optional<Employee> emp3 = Optional.ofNullable(e3);
        Optional<Employee> emp4 = Optional.ofNullable(e4);
        System.out.println(emp1.get().name + " " + emp1.get().id + " " + emp1.get().salary);
        System.out.println(emp2.get().name + " " + emp2.get().id + " " + emp2.get().salary);
        System.out.println(emp3.get().name + " " + emp3.get().id + " " + emp3.get().salary);
        System.out.println(emp4.get().name + " " + emp4.get().id + " " + emp4.get().salary);
    }
}
