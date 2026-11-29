public class PhishingCheckerTest {
    public static void main(String[] args) {
        PhishingChecker checker = new PhishingChecker();
        int passed = 0;

        if (!checker.isPhishing("https://google.com")) {
            System.out.println("Test 1 PASSED - Safe URL");
            passed++;
        }
        if (checker.isPhishing("http://facebook.com@fake.com")) {
            System.out.println("Test 2 PASSED - @ symbol detected");
            passed++;
        }
        if (checker.isPhishing("http://192.168.1.1/login")) {
            System.out.println("Test 3 PASSED - IP detected");
            passed++;
        }
        if (!checker.isPhishing("")) {
            System.out.println("Test 4 PASSED - Empty URL");
            passed++;
        }
        System.out.println("Result: " + passed + "/4 tests passed");
    }
                           }
