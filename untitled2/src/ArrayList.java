// demonstrate Arraylist.
import java.util.*;
class ArrayListDemo {
    public static void main (String [] args){
        // create an array list.
        ArrayList al= new ArrayList();
        System.out.println ("initial size of al: " + al.size());
        // add elements to the array list 
        al.add("C");
        al.add("A");
        al.add("E");
        al.add("B");
        al.add("D");
        al.add("F");
        al.add(1,"A2");
        System.out.println("Size of al after additions: " + al.size());
        // display the array list 
        System.out.println("Content of al: "+ al);
        // remove elements from the array list
        al.remove("F");
        al.remove(2);
        System.out.println("size of the al after deletions : " + al.size());
        System.out.println ("contents of al: " + al);
    }
}