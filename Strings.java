
public class Strings {

    public static void main(String[] args) {
        
        StringBuilder sb = new StringBuilder("tony");

            System.out.println(sb);
         
            //char at index 0 
            System.out.println(sb. charAt(2));

           // set char at index 0

           sb.setCharAt(0, 't');
           System.out.println(sb);
        
         // delete 

        sb.delete(1, 3);
        System.out.println( sb);
    }
}