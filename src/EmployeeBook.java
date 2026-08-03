import static java.lang.String.format;

public class EmployeeBook {

    private Employee[] list = new Employee[10];

    public boolean addEmployee(Employee newEmployee) {
        if (newEmployee == null){
            return false;
        }
        for (int i = 0; i < list.length; i++) {
            if (list[i] == null) {
                list[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public void getAllEmployees(){
        for (Employee element : list) {
            if (element == null) {
                continue;
            }
            System.out.println(element.toString());
        }
    }


    public void averageWage(){
        int count = 0;
        int sum = 0;
        for (Employee element: list){
            if (element != null){
                sum += element.getWage();
                count++;
            }
        }
        System.out.println("Средняя заработная плата: " + (sum/count) + " рублей");
    }

    public void tax(String formula){
        for (Employee element: list){
            if (element != null){

                switch (formula){
                    case "PROPORTIONAL":
                        System.out.println("Налог сотрудника номер " + element.getId() + " составляет " + (format("%.2f",element.getWage() * 0.13)) + " рублей");
                        break;
                    case "PROGRESSIVE":
                        if (element.getWage() <= 150){
                            System.out.println("Налог сотрудника номер " + element.getId() + " составляет " + (format("%.2f",element.getWage() * 0.13)) + " рублей");
                            break;
                        }
                        if (element.getWage() > 150 && element.getWage() <= 350) {
                            System.out.println("Налог сотрудника номер " + element.getId() + " составляет " + (format("%.2f",element.getWage() * 0.17)) + " рублей");
                            break;
                        }else {
                            System.out.println("Налог сотрудника номер " + element.getId() + " составляет " + (format("%.2f",element.getWage() * 0.21)) + " рублей");
                            break;
                        }
                    default:
                        System.out.println("Ошибка выбора формулы расчета");
                        break;
                }
            }
        }
    }

    public void index(int dept, int indexProcent){
        for (Employee element: list){
            if (element != null){
                if (element.getDept() != dept) {
                    continue;
                }
                else {
                    element.setWage(indexProcent * element.getWage() / 100 + element.getWage());
                }
            }
        }
    }

    public void wageIsMore(int dept, int sum){
        for (int i = 0; i < list.length; i++){
            if (list[i] != null) {
                if (dept != list[i].getDept()) {
                    continue;
                } else if (sum < list[i].getWage()) {
                    System.out.print("Индивидуальный номер: " + list[i].getId() + ", ");
                    list[i].printShortInfo();
                    break;
                }
            }
        }
    }

    public void wageIsLess(int wage, int employeeNumber){
        int count = 0;
        int i = 0;
        while (i < list.length){
            if (list[i] != null) {
                if (list[i].getWage() < wage) {
                    if (count <= employeeNumber - 1) {
                        System.out.println(list[i].toString());
                        count++;
                        i++;
                    } else break;
                } else {
                    i++;
                }
            }
        }
        System.out.println(count);
    }

    public boolean findEmployee(Employee employee){
        for (int i = 0; i < list.length; i++){
            if (list[i] != null){
                if (employee.getWage() == list[i].getWage()){
                    return true;
                }

            }
        }
        return false;
    }

    public Employee findEmploeeId(int id){
        for (Employee element: list) {
            if (id == element.getId()){
                System.out.println(element.toString());
                return element;
            }
        }
        return null;
    }
}



