class employeee {

    String Name;
    int employeeId;
    double basicSalary;
    double grossSalary;
    int DA;
    int HRA;

    employeee(String N, int I, double BS, int DA, int HRA) {
        Name = N;
        employeeId = I;
        basicSalary = BS;
        this.DA = DA;
        this.HRA = HRA;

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
class empl {
    public static void main(String[] args){
        employeee e = new employeee("DANISH", 12035, 5001.10, 1500, 1050);
        e.calculate();
        e.show();
    }
}