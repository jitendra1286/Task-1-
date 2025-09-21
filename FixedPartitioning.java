import java.util.Scanner;

public class FixedPartitioning {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of partitions: ");
        int n = sc.nextInt();
        int[] partitions = new int[n];
        boolean[] allocated = new boolean[n];

        System.out.println("Enter sizes of each partition:");
        for (int i = 0; i < n; i++) {
            System.out.println("partition " + (i+1)+ ":" );
            partitions[i] = sc.nextInt();
            allocated[i] = false;
            
        }
        

    }
}