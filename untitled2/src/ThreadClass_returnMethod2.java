class workr{
    String workername;
    String workname;
    float hourworked;
    float wageperhour;
    float totalwage;

    void maindata(){
        workername = "Rahul";
        workname = "counter man";
        hourworked = 10;
        wageperhour = 88;
    }
    float calc()
    {
        totalwage= hourworked*wageperhour;
        return totalwage;
    }
  }
//  void workrShow()
//  {
//      System.out.println("Worker name = " + workername);
//      System.out.println("Work name = " + workname);
//  }
class Mainn
{
    public static void main (String []args){
        float wages;
        workr w = new workr();
        w.maindata();
        wages = w.calc();
      //  w.workrShow();
        System.out.println("Total wages = " + wages);
    }
}