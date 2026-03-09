class employee {

    private final String name;
    private final double baseSalary;
    private final String Role;

    public employee(String name, Double baseSalary, String Role) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.Role = Role;
    }

    public String getRole() {
        return Role;
    }

    public String getName() {
        return name;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public void printInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Role: " + getRole());
        System.out.println("Salary: " + calculateSalary());
    }
}

class manager extends employee {
    private final double bonus = 2000000;

    public manager(String name, Double baseSalary, String Role) {
        super(name, baseSalary, Role);
    }

    @Override
    public final double calculateSalary() {
        return super.calculateSalary() + bonus;
    }

    @Override
    public final String getRole() {
        return "Manager";
    }

    @Override
    public void printInfo() {
        super.printInfo();
    }
}

class programmer extends employee {
    private final double bonus = 1000000;

    public programmer(String name, Double baseSalary, String Role) {
        super(name, baseSalary, Role);
    }

    @Override
    public final double calculateSalary() {
        return super.calculateSalary() + bonus;
    }

    @Override
    public final String getRole() {
        return "Programmer";
    }

    @Override
    public void printInfo() {
        super.printInfo();
    }
}

class intern extends employee {
    private final double bonus = 300000;

    public intern(String name, Double baseSalary, String Role) {
        super(name, baseSalary, Role);
    }

    @Override
    public final double calculateSalary() {
        return super.calculateSalary() + bonus;
    }

    @Override
    public final String getRole() {
        return "Intern";
    }

    @Override
    public void printInfo() {
        super.printInfo();
    }
}

public class Main {
    public static void main(String[] args) {
        employee[] employees = new employee[4];
        employees[0] = new manager("Alya", 5000000.0, "Manager");
        employees[1] = new programmer("Budi", 4000000.0, "Programmer");
        employees[2] = new intern("Citra", 4500000.0, "Programmer");
        employees[3] = new employee("Dinar", 2000000.0, "Intern");

        for (employee emp : employees) {
            emp.printInfo();
            System.out.println();
        }

        System.out.println("Total Payroll: " + String.format("Rp %.2f", new Main().calculatePayroll(employees))); // ini
                                                                                                                  // pake
                                                                                                                  // AI
                                                                                                                  // karena
                                                                                                                  // kalau
                                                                                                                  // tidak
                                                                                                                  // pake
                                                                                                                  // notasi
                                                                                                                  // ilmiah
    }

    public double calculatePayroll(employee[] employees) {
        double totalPayroll = 0;
        for (employee emp : employees) {
            totalPayroll += emp.calculateSalary();
        }
        return totalPayroll;
    }
}