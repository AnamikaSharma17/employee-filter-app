import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args){
        List<Employee> employees = Arrays.asList(
                new Employee("Gagan Sharma", "Engineering", 100000),
                new Employee("Anamika Sharma", "Engineering", 95000),
                new Employee("Chitti", "Lawyer", 80000),
                new Employee("Ravi", "Police", 75000),
                new Employee("Monu", "Teacher", 60000),
                new Employee("Kavi", "Chef", 50000)
        );

        System.out.println("========================= Filter by Salary ===========================");
        employees.stream().filter((e) -> e.getSalary() > 50000).forEach((e)-> System.out.println(e));

        System.out.println("========================= Sorted by Names ============================");
        employees.stream().sorted((e1,e2) -> e1.getName().compareTo(e2.getName())).forEach(e -> System.out.println(e));

        System.out.println("========================= Highest Paid Employee =======================");
        Optional<Employee> op = employees.stream().max((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
        op.ifPresent(e -> System.out.println(e));

        System.out.println("========================= Filter by Department ===========================");
        employees.stream().filter((e) -> e.getDepartment().equals("Engineering")).forEach((e)-> System.out.println(e));

        System.out.println("========================= Filter by Name ===============================");
        Optional<Employee> oo = employees.stream().filter(e -> e.getName().equals("Anamika Sharma")).findFirst();
        if (oo.isPresent()){
            System.out.println(oo.get());
        }else{
            System.out.println("Employee not found");
        }
    }
}
