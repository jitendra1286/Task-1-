import java.util.*;

class Dynamicstack {
    private LinkedList<Integer> stack = new LinkedList<>();

    // Push element
    public void push(int data) {
        stack.addLast(data);
        System.out.println(data + " pushed");
    }

    // Pop element
    public void pop() {
        if (stack.isEmpty()) {
            System.out.println("Stack Underflow");
        } else {
            int val = stack.removeLast();
            System.out.println(val + " popped");
        }
    }

    // Peek element
    public void peek() {
        if (stack.isEmpty()) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top Element: " + stack.getLast());
        }
    }

    // Display stack
    public void display() {
        System.out.println("Stack: " + stack);
    }

    public static void main(String[] args) {
        Dynamicstack st = new Dynamicstack();

        st.push(10);
        st.push(20);
        st.push(30);
        st.display();

        st.pop();
        st.peek();
        st.display();
    }
}
