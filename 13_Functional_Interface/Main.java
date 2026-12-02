@FunctionalInterface
interface Welcome {
    void display();
}

@FunctionalInterface
interface EmployeeMessage {
    void Show(String name);
}

@FunctionalInterface
interface SalaryIncrement {
    double Increment(double salary);
}

@FunctionalInterface
interface SalaryCalculator {
    double calculate(double sal, double bonus);
}

@FunctionalInterface
interface EmployeeDetails {
    void params(String name, double salary);
}

class Main {
    public static void main(String[] args) {

        Welcome welcome = () -> {
            System.out.println("Welcome to Employee Management System!");
        };

        welcome.display();

        EmployeeMessage empMsg = name -> {
            System.out.println("Hello : " + name);
        };

        empMsg.Show("Roy");

        SalaryIncrement salInc = sal -> sal * 1.10;
        System.out.printf("Incremented Salary : %.2f\n", salInc.Increment(100000));

        SalaryCalculator salCal = (sal, bonus) -> sal + bonus;
        System.out.printf("Total Salary : %.2f\n", salCal.calculate(100000, 20000));

        EmployeeDetails empDet = (name, sal) -> {
            System.out.printf("Salary of : %s is %.2f\n", name, sal);
        };
        empDet.params("Roy", 100000);
    }
}