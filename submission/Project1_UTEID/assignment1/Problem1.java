package assignment1;

/*
 * Starter implementation for Assignment #1, Problem 1.
 *
 * IMPORTANT: This implementation is intentionally imperfect.
 * Your job is NOT to replace it immediately. First, develop a strong
 * test suite that exposes its defects and documents the intended
 * behavior described in the assignment.
 */
public class Problem1 {

    public static long largestProduct(String s, int n) {
        long largest = 0;
        int len = s.length();
        int maxLen = Math.min(n, len);

        // Intentionally imperfect implementation.
//        for (int i = 0; i <= s.length() - n; i++) {
//            long product = 1;
//            for (int j = 0; j < n; j++) {
//                product *= (s.charAt(i + j) - '0');
//            }
//            if (product > largest) {
//                largest = product;
//            }
//        }

        for(int i = 0; i < len; i++) {
            long product = 1;
            for(int j = i; j < Math.min(len, i+maxLen); j++) {
                int digit = s.charAt(j) - '0';
                product *= digit;
                if(product > largest) {
                    largest = product;
                }
            }
        }

        return largest;
    }


    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        String s = scanner.nextLine();
        System.out.println(largestProduct(s, n));
    }
}
