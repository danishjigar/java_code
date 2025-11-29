// Demonstrate when constructor are called
// Create a super class

 class AB {
    AB(){
        System.out.println("Inside AB's constructor.");
    }
}
// Create a subclass by extending Class A
class BA extends AB {
    BA(){
        System.out.println("Inside BA's Constructor.");
    }
}
// create another subclass by extending B
class CB extends BA {
    CB(){
        System.out.println("Inside CB.'s constructor.");
    }
}
class CallingCons{
    public static void main( String []args){
        CB c = new CB();
  }
}