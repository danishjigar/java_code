// Dynamic method dispatch

class AB1 {
    void callme(){
        System.out.println("Inside AB1's constructor.");
    }
}
// Create a subclass by extending Class A
class BA1 extends AB1 {
    //override callme
    void callme(){
        System.out.println("Inside BA1's Constructor.");
    }
}
// create another subclass by extending B
class CB1 extends BA1 {
    void callme (){
        System.out.println("Inside CB1cc's constructor.");
    }
}
class dispatch{
    public static void main( String []args){
       AB1 a= new AB1(); // object of type AB1
       BA1 b= new BA1(); // object of type BA1
       CB1 c= new CB1(); // object of type CB1
       AB1 r; // obtains a reference of type AB
       r = a; // r refers to a B object
       r.callme(); // calls AB's versionof callme
       r=b;
       r.callme();
       r=c;
       r.callme();
    }
}