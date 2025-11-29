 class A2 {
     void meth(){
        System.out.println("This is final method. ");
    }
}
class B2 extends A2 {
    void meth() { //ERROR! Can't override.
        System.out.println("Illegal! ");
    }
}
class FinallDemo{
    public static void main(String [] args){
        B2 b2 = new B2();
        b2.meth();
    }
}