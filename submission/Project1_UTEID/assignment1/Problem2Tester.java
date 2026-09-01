package assignment1;

/** Student-written tests for Problem 2. Add your own test cases below. */
public class Problem2Tester {
    public static void main(String[] args) {
        String input = "The wicked wizard`s wily wraith garnishes his master`s pasta with garlic.";
        String expected = "wizard`s" + System.lineSeparator()
                + "garnishes" + System.lineSeparator();

        TestSupport.checkEquals(expected,
                Problem2.findDollarWords(input),
                "assignment example");

        // TODO: Add tests that exercise distinct behaviors and boundary cases.
        //Test case of mixed/uppercase and non-breaking punctuation value 0
        String inputCasing = "WIZARD'S GARNISHES";
        String expectedCasing = "WIZARD'S" + System.lineSeparator() + "GARNISHES" + System.lineSeparator();
        TestSupport.checkEquals(expectedCasing, Problem2.findDollarWords(inputCasing), "test case handles punctuation without breaking word and mixed casing");

        //Test case of empty input string
        TestSupport.checkEquals("", Problem2.findDollarWords(""), "test case handles empty input string");

        //Test case of spacing-related edge cases
        String inputSpacing = "  wizard`s   garnishes  ";
        TestSupport.checkEquals(expected, Problem2.findDollarWords(inputSpacing), "test case handles leading/trailing/multiple spaces");


        TestSupport.finish();
    }
}
