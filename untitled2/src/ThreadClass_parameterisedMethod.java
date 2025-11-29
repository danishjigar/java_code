class student{
    String Name;
    int Rollno;

    void getstudent(String N, int Roll)
    {
        Name = N;
        Rollno = Roll;
    }
    void showstudents()
    {
        System.out.println(Name);
        System.out.println(Rollno);
    }
}
class Demo2
{
    public static void main(String [] args)
    {
        student s= new student();
        s.getstudent("RAhul", 18);
        s.showstudents();
    }
}