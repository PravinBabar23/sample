import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;



public class hello {

    public static void main(String[] args) throws  Exception {

        ArrayList al = new ArrayList();
        al.add("A");
        al.add("B");
        al.add("C");

        Iterator itr= al.iterator();

        while(itr.hasNext()){
            String s= (String)itr.next();
            System.out.println(s);

        }

    al.add("D");
        System.out.println(al);   //codification ExceptionncurrentMo

    }

}
















