import java.util.*;

public class Aarraylargest {
public static int getLargest(int numbers[]) {
    int largest = Integer.MIN_VALUE;
    smallest = Integer.MAX_VALUE;


    for(int i=0; i < numbers.length; i++) {
       
        if(largest < numbers[i]) {
            largest = numbers[i];
        }

         
        
        
      }
  return largest;

}

public static void main(String[] args) {

    int numbers[] = {1, 2, 3, 4, 6, 5};


    System.out.println("largest value is :" + getLargest(numbers));



}
}