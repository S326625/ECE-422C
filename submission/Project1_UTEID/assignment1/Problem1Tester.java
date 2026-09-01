package assignment1;

/** Student-written tests for Problem 1. Add your own test cases below. */
public class Problem1Tester {
    public static void main(String[] args) {
        // Example of the required format only. Replace/add cases based on the specification.
        TestSupport.checkEquals(5832L,
                Problem1.largestProduct("9989", 4),
                "example-sized prefix");

        // TODO: Add tests that exercise distinct behaviors and boundary cases.

        //Test case where a shorter sequence avoids zero and gives max product
        TestSupport.checkEquals(81L, Problem1.largestProduct("1099", 3), "shorter sequence avoids zero");

        //Test case with minimum n (n=2)
        TestSupport.checkEquals(42L, Problem1.largestProduct("67", 2), "two adjacent digits");

        //Test case where all length-n windows contain a zero, but smaller windows give positive product
        TestSupport.checkEquals(72L, Problem1.largestProduct("980", 3), "zero in n-length window gives smaller valid product");

        TestSupport.finish();
    }
}
