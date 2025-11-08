
class Employees {
    String empName;
    int empID;
    class salary{
    int basic;
    int hra;
    int pf;
    void displaySalary(){
        System.out.println("Salary is :"+basic+""+hra+""+pf);   
    }
    }
    class JoiningDate{
    int day;
    int month;
    int year;
    void displayJoiningDate(){
        System.out.println("Joining Date: "+day+""+month+""+year);
    }
    }
    
    void displayEmployee(){
        System.out.println("Name of employee : "+empName);
        System.out.println("Employee ID is : "+empID);
        salary s=new salary();
        s.basic=40000;
        s.hra=10000;
        s.pf=2000;
        s.displaySalary();
        JoiningDate j=new JoiningDate();
        j.day=1;
        j.month=1;
        j.year=2025;
        j.displayJoiningDate();
    }
}
public class Employee{
public static void main(String [] args){
Employees e=new Employees();
e.empName="Priyanshi";
e.empID=12345678;
e.displayEmployee();
}
}
