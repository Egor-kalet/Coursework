import java.util.Objects;

public class Employee {

    private int id;
    private String name;
    private int dept;
    private int wage;

    private static int idCount = 1;

    public Employee(String name, int dept, int wage){
        this.id = idCount++;
        this.name = name;
        this.dept = dept;
        this.wage = wage;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getDept(){
        return dept;
    }
    public int getWage(){
        return wage;
    }


    public void setDept(int dept){
        this.dept = dept;
    }
    public void setWage(int wage){
        this.wage = wage;
    }

    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        }
        if (o == null || getClass() != o.getClass()){
            return false;
        }

        Employee employee = (Employee) o;

        return wage == employee.wage && Objects.equals(wage,employee.wage);
    }

    @Override
    public String toString(){
        return "Индивидуальный номер: " + id + ", имя сотрудника: " + name + ", отдел: " + dept + ", зарплата: " + wage + " рублей";
    }

    public void printShortInfo(){
        System.out.println("Имя сотрудника: " + name + ", заработная плата: " + wage + "рублей");
    }
}
