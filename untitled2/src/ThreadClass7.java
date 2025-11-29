class ressort {
    String customerName;
    //char name[20];
    int Rno; //room number
    float Charges;
    int Days;
    float Amount;

    void getData() {
        customerName = "aman";
        Rno = 26;
        Charges = 10000;
        Days = 4;
    }


    void compute() {
        Amount = Charges * Days;
        if (Amount > 11000) {
            Amount = 1.02f * Amount;
        }}
    void show() {
        System.out.println("customer name: " + customerName);
        System.out.println("Room number: " + Rno);
        System.out.println("stayed for: " + Days + "days");
        System.out.println("Charges: " + Amount);
    }
}

class danish {
    public static void main(String[] args) {
        ressort r = new ressort();
        r.getData();
        r.compute();
        r.show();
    }
}


