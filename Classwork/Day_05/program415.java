import java.util.*;

class program415
{
    public static void main(String A[])
    {
        LinkedList <Integer> lobj = new LinkedList <Integer>();
    
        lobj.add(11);
        lobj.add(21);
        lobj.add(51);
        lobj.add(101);
        lobj.add(111);  
        
        // Iterator iobj = new iterator();
        Iterator iobj = lobj.iterator();

        while(iobj.hasNext())
        {
            System.out.println(iobj.next());
        }
    }
}