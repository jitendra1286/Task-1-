
import java.util.Scanner;
public class Arrays {

    public static void main(String[] args) {
        
        int[] marks = new int[3];
        marks[0] = 96;
        marks[1] = 97;
        marks[2] = 98;

        System.out.println(marks[0]);
       System.out.println(marks[1]);
       System.out.println(marks[2]);

       for(int i = 0; i <3; i++) {
        System.out.println(marks[i]);
       }

      //int marks[] = new int[3];

     //  int marks[] = { 86,87,88 };

       for (int i = 0; i < 3; i++) { 
       System.out.println(marks[i]);
           
       } 
       Scanner sc = new Scanner(System.in);
       int size = sc.nextInt();

       int number[] = new int[size];

          for (int i = 0; i < size; i++) {
            number[i] = sc.nextInt();
          }


       for (int i = 0; i < size; i++) {
           System.out.println(number[i]);
       }


    }
}