import java.util.Objects;

public class Employee {

    public Employee(int id,String name, int dept, int wage){
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.wage = wage;
    }


    private int id;
    private String name;
    private int dept;
    private int wage;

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



    public void setId(int id){
         this.id = id;
    }
    public void setName(String name){
        this.name = name;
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
