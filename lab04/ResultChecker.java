public class ResultChecker {
    // Node 1 includes the declaration and the first decision.
    public static String getResult(int marks, int attendance) {
        String result;
        if (attendance < 75) {       // Node 1
            result = "Not eligible"; // Node 2
        } else if (marks >= 80) {    // Node 3
            result = "Distinction"; // Node 4
        } else if (marks >= 50) {    // Node 5
            result = "Pass";        // Node 6
        } else {
            result = "Fail";        // Node 7
        }
        return result;               // Node 8
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java ResultChecker.java marks attendance");
            return;
        }
        System.out.println(getResult(Integer.parseInt(args[0]), Integer.parseInt(args[1])));
    }
}
