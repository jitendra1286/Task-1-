public class LargestinArray {
    public static void main(String[] args) {
        int[] numbers = {10, 34, 15, 20, 50, 23} ;
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if(numbers[i] > max) {
                max = numbers[i];
            }
            
        }
        System.out.println("Largest numbers:"  + max);
    }
}