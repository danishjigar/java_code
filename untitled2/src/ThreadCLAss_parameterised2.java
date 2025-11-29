class employe {

    String Name;
    int employeeId;
    double basicSalary;
    double grossSalary;
    int DA;
    int HRA;

    void getemploye(String N, int I, double BS, int DA, int HRA) {
        Name = N;
        employeeId = I;
        basicSalary = BS;
        DA = DA;
        HRA = HRA;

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
class emp {
    public static void main(String[] args){
        employe e = new employe();
        e.getemploye("DANISH", 12035, 5001.10, 1500, 1000);
        e.calculate();
        e.show();
    }
}