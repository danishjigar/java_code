class worker{
    String workername;
    String workname;
    float hourworked;
    float wageperhour;
    float totalwage;

    void readData(){
        workername = "Rahul";
        workname = "counter man";
        hourworked = 10;
        wageperhour = 88;
    }
    void calculate(){
        totalwage= hourworked*wageperhour;
    }
    void displayWorkerDetails() {
        System.out.println("Worker name = " + workname);
        System.out.println("Work name = " + workname);
        System.out.println("Total wages = " + totalwage);
    }
    }
    class Main
    {
        public static void main (String []args){
            worker w =new worker();
            w.readData();
            w.calculate();
            w.displayWorkerDetails();
        }
        }