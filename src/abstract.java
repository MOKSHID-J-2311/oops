abstract class employee{
    abstract void  calculate_salary();
    }

class full_time_employee extends employee {

    void calculate_salary() {
        int salary = 25000;
        System.out.println("the 1 month salary of the full time employee is :"+salary);
        int yearly_salary = salary * 12;
        System.out.println("the 12 month salary of the full time employee is :"+yearly_salary);
    }
    }
class part_time_employee extends employee {
    void calculate_salary() {
        System.out.println("the 1 month salary of the part time employee is 10000");
        int salary = 10000;
        int yearly_salary = salary * 12;
        System.out.println("the 12 month salary of the part time employee is :"+yearly_salary);
    }
}
class abs{
    public static void main(String[] args) {
 employee f = new full_time_employee();
 f.calculate_salary();
 employee g = new part_time_employee();
 g.calculate_salary();

    }
}