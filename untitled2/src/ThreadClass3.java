class Student {
    String Name;
    int RollNo;

    void getStudent() {
        Name = "Danish";
        RollNo = 13;

    }

    void show() {
        System.out.println(Name);
        System.out.println(RollNo);
    }
}
class Result{
    public static void main(String args[]){
          Student s = new Student();
          s.getStudent();
          s.show();
    }
}