import java.util.ArrayList;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Scanner;

public class EmployeeList
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Employee> employees=new ArrayList<>();

        while (true)
        {
            System.out.println("\n***Employee List***\n"+
                    "1.Add employee\n"+
                    "2.Remove employee\n"+
                    "3.Update employee salary\n"+
                    "4.Print all employees\n"+
                    "5.Print names of employees in a given department\n"+
                    "6.Find highest-paid employee\n"+
                    "7.Calculate average salary\n"+
                    "8.Convert all employee names to uppercase\n"+
                    "9.Sort employees by salary\n"+
                    "10.Back to main menu");
            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name=sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter department: ");
                    String department=sc.nextLine();

                    Employee emp=new Employee(id,name,salary,department);
                    employees.add(emp);
                    System.out.println("Employee added");
                    break;
                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId=sc.nextInt();
                    boolean removed=false;
                    for(int i=0;i<employees.size();i++)
                    {
                        Employee empl=employees.get(i);
                        if(empl.getId()==removeId)
                        {
                            employees.remove(i);
                            removed=true;
                            break;
                        }
                    }
                    System.out.println(removed ?"Employee removed":"Employee not found");
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    int updateId=sc.nextInt();
                    System.out.print("Enter new salary: ");
                    double newSalary=sc.nextDouble();
                    boolean updated=false;
                    for(int i=0;i<employees.size();i++)
                    {
                        Employee empl=employees.get(i);
                        if (empl.getId()==updateId)
                        {
                            empl.setSalary(newSalary);
                            updated = true;
                            break;
                        }
                    }
                    System.out.println(updated ? "Salary updated":"Employee not found");
                    break;
                case 4:
                    System.out.println("Employees are:");
                    for (int i=0;i<employees.size();i++)
                    {
                        Employee empl = employees.get(i);
                        System.out.println(empl);
                    }
                    break;

                case 5:
                    System.out.println("Enter department name:");
                    String dept= sc.nextLine();
                    System.out.println("\nEmployees in "+dept+"department are:");
                    employees.stream().filter(em->em.getDepartment().
                            equalsIgnoreCase(dept)).map(Employee::getName).
                            forEach(System.out::println);
                    break;

                case 6:
                    Optional<Employee>highestPaid=employees.stream().
                            max((em1,em2)->Double.compare(em1.getSalary(),em2.getSalary()));
                    highestPaid.ifPresentOrElse(em-> System.out.println("Highest paid employee"+em),
                            ()-> System.out.println("No employees found"));
                    break;
                case 7:
                    OptionalDouble avgSalary=employees.stream().mapToDouble(Employee::getSalary).
                            average();
                    if (avgSalary.isPresent())
                        System.out.println("Average salary:"+avgSalary.getAsDouble());
                    else
                        System.out.println("No employees to calculate average");
                    break;
                case 8:
                    System.out.println("Employee names in uppercase:");
                    employees.stream().map(em->em.getName().toUpperCase()).
                            forEach(System.out::println);
                    break;
                case 9:
                    System.out.println("\nEmployees sorted by salary:");
                    employees.stream().sorted((em1,em2)->Double.compare(em1.getSalary(),em2.getSalary())).
                    forEach(System.out::println);
                    break;
                case 10:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }


}

