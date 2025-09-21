
import java.util.Stack;


public class simpleStack {

    public static void main(String[] args) {
        
        // create a stack of Integers 

        Stack <Integer> stack = new Stack<>();

        stack.push(5);
         stack.push(10);
          stack.push(15);
    
    // print stack
    System.out.println(stack);

    // pop element 
    System.out.println("popped : " + stack.pop());

    // peek element 
    System.out.println("Top : " + stack.peek());

    }
}