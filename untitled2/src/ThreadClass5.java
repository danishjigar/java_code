import java.util.Scanner;

class teacher {
 String studentname;
 int rollnumber;
 float eng;
 float science;
 float math;
 float total;
 //Scanner sc=new Scanner(System.in);
 void readData(){
     studentname= "john";
     rollnumber= 25;
     eng=78;
     math=62;
     science=83;
 }
 void calculate(){
     total=eng+math+science;
 }
 void displayData(){
     System.out.println("studentname="+studentname);
     System.out.println("rollnumber="+rollnumber);
     System.out.println("total="+total);
 }
}
class shows {
    public static void main(String [] args){
        teacher t=new teacher();
        t.readData();
        t.calculate();
        t.displayData();
    }
}
