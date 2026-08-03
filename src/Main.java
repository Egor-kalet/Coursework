public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Ivanov Ivan Ivanovich",1,100);
        Employee e2 = new Employee("Smirnow Andey Petrovich",2,150);
        Employee e3 = new Employee("Abramov Ivan Alexandrovich",3,200);
        Employee e4 = new Employee("Rodionov Sergey Ivanovich",4,350);
        Employee e5 = new Employee("Ivanov Andey Sergeevich",5,400);
        Employee e6 = new Employee("Sidorov Dmitry Petrovich",3,330);
        Employee e7 = new Employee("Kopilov Mihail Andreevich",2,270);
        Employee e8 = new Employee("Ivanov Alexandr Alexandrovich",3,190);
        Employee e9 = new Employee("Mironov Nikita Andreevich",5,220);
        Employee e10 = new Employee("Ivanov Vladislav Alexandrovich",1,410);
        Employee e11 = new Employee("Petrov Vladimir Andreevich",3,320);


        EmployeeBook eb = new EmployeeBook();
        eb.addEmployee(e1);
        eb.addEmployee(e2);
        eb.addEmployee(e3);
        eb.addEmployee(e4);
        eb.addEmployee(e5);
        eb.addEmployee(e6);
        eb.addEmployee(e7);
        eb.addEmployee(e8);
        eb.addEmployee(e9);
        eb.addEmployee(e10);
        eb.addEmployee(e11);

        eb.getAllEmployees();
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.averageWage();
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.tax("PROGRESSIVE");
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.index(1, 5);
        eb.getAllEmployees();
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.wageIsMore(3,250);
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.wageIsLess(230,4);
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        System.out.println(eb.findEmployee(e3));
        System.out.println(eb.findEmployee(e11));
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.findEmploeeId(6);
    }
}