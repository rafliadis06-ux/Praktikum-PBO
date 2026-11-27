// Super Class
class Employee {
    int salary = 8000000;

    public void infoCompany() {
        System.out.println("Employee in UEU");
    }
}

// Sub Class 1 (dari contoh PPT)
class Lecturer extends Employee {
    int benefits = 5000000;
}

// Sub Class 2 (tambahan baru)
class Staff extends Employee {
    int overtimePay = 1500000;
}

// Sub Class 3 (tambahan baru)
class Manager extends Employee {
    int bonus = 7000000;
}

// Main Class
public class MainEmployee {
    public static void main(String[] args) {
        Lecturer lec = new Lecturer();
        lec.infoCompany();
        System.out.println("Jabatan  : Lecturer");
        System.out.println("Salary   : " + lec.salary);
        System.out.println("Benefits : " + lec.benefits + "\n");

        Staff stf = new Staff();
        stf.infoCompany();
        System.out.println("Jabatan  : Staff");
        System.out.println("Salary   : " + stf.salary);
        System.out.println("Overtime : " + stf.overtimePay + "\n");

        Manager mgr = new Manager();
        mgr.infoCompany();
        System.out.println("Jabatan  : Manager");
        System.out.println("Salary   : " + mgr.salary);
        System.out.println("Bonus    : " + mgr.bonus);
    }
}