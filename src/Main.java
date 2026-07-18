public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee(1,"Ivanov Ivan Ivanovich",1,100);
        Employee e2 = new Employee(2,"Smirnow Andey Petrovich",2,150);
        Employee e3 = new Employee(3,"Abramov Ivan Alexandrovich",3,200);
        Employee e4 = new Employee(4,"Rodionov Sergey Ivanovich",4,350);
        Employee e5 = new Employee(5,"Ivanov Andey Sergeevich",5,400);
        Employee e6 = new Employee(6,"Sidorov Dmitry Petrovich",3,330);
        Employee e7 = new Employee(7,"Kopilov Mihail Andreevich",2,270);
        Employee e8 = new Employee(8,"Ivanov Alexandr Alexandrovich",3,190);
        Employee e9 = new Employee(9,"Mironov Nikita Andreevich",5,220);
        Employee e10 = new Employee(10,"Ivanov Vladislav Alexandrovich",1,410);


        EmployeeBook eb = new EmployeeBook();
        eb.EmployeeBook(e1);
        eb.EmployeeBook(e2);
        eb.EmployeeBook(e3);
        eb.EmployeeBook(e4);
        eb.EmployeeBook(e5);
        eb.EmployeeBook(e6);
        eb.EmployeeBook(e7);
        eb.EmployeeBook(e8);
        eb.EmployeeBook(e9);
        eb.EmployeeBook(e10);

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
        System.out.println(eb.equals(e3));
        System.out.println("/////////////////////////////////////////////////////////////////////////////////////////");
        eb.findEmploeeId(6);
    }
}