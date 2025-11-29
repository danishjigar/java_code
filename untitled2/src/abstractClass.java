// A simple demonstration of abstract.
abstract class A1 {
    abstract void callme();
    // concrete methods are still allowed in abstract classes.
    void callmetoo() {
        System.out.println("This is a concrete method. ");
    }
}
 class  B1 extends A1 {
    void callme(){
        System.out.println( "B1's implementation of callme. ");
    }
 }
 class abstractDemo{
    public static void main(String [] args){
        B1 b1 = new B1();
        b1.callme();
        b1.callme();
    }
 }