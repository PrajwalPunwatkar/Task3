import java.util.*;

// Custom exception for invalid age
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// Employee class to hold employee details
class Employee {
    String name;
    int age;
    double salary;

    // Constructor to initialize employee data
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    // To display employee details in a readable way
    @Override
    public String toString() {
        return "Employee{" +
                "Name='" + name + '\'' +
                ", Age=" + age +
                ", Salary=" + salary +
                '}';
    }

    // Function to validate age
    public static int validateAge(int age) throws InvalidAgeException {
        if (age < 18 || age > 65) {
            // Age should be between 18 and 65
            throw new InvalidAgeException("❌ Invalid Age! Age must be between 18 and 65.");
        }
        return age; // return valid age
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        List<Employee> employees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Employee " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = sc.next();

            int age = 0;
            boolean valid = false;

            // Keep asking until user enters valid age
            while (!valid) {
                try {
                    System.out.print("Age: ");
                    age = sc.nextInt();

                    // Call function to validate
                    age = validateAge(age);
                    valid = true; // valid age entered

                } catch (InvalidAgeException e) {
                    System.out.println(e.getMessage()); // show error message
                }
            }

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            employees.add(new Employee(name, age, salary));
        }

        // Print original list
        System.out.println("\nOriginal List of Employees:");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // Sort by salary in descending order
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.salary, e1.salary); // High salary first
            }
        });

        System.out.println("\nEmployees Sorted by Salary (Descending):");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // Sort by name in ascending order
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.name.compareTo(e2.name); // A-Z
            }
        });

        System.out.println("\nEmployees Sorted by Name (Ascending):");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        sc.close();
    }
}