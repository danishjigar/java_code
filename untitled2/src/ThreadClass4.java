class employee {

    String Name;
    int employeeId;
    int basicSalary;
    int grossSalary;
    int DA;
    int HRA;

    void getemployee() {
        Name = "john";
        employeeId = 10484;
        basicSalary = 50000;
        DA = 5000;
        HRA = 2000;

    }
    void calculate(){
        grossSalary = basicSalary + DA + HRA;
    }

    void show() {
        System.out.println("name = " + Name);
        System.out.println("ID ="+ employeeId);
        System.out.println("Gross Salary = " + grossSalary);
    }
}
class Demo {
    public static void main(String[] args){
        employee e = new employee();
        e.getemployee();
        e.calculate();
        e.show();
    }
}
