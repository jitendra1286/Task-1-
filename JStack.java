import java.util.Stack;

public class JStack {
    public static void main(String[] args) {
        
        Stack <Integer> stack = new Stack<>();

      
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);

        int popped = stack.pop();
        System.out.println("popped element : " + popped);

        System.out.println("stack after pop :" + stack);

        System.out.println("Is stack empty :" + stack.empty());
    }
}