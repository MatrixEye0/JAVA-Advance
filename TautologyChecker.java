import java.util.*;
public class TautologyChecker {

    static boolean P, Q;

    // Logical implication: P -> Q
    static boolean implication(boolean p, boolean q) {
        return !p || q;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== LOGIC STATEMENT CHECKER =====");

        System.out.println("Enter statement:");
        System.out.println("1. If P then Q");
        System.out.println("2. P and Q");
        System.out.println("3. P or Q");
        System.out.println("4. Not P");
        System.out.println("5. P if and only if Q");

        String statement = sc.nextLine().toLowerCase();

        int trueCount = 0;
        int falseCount = 0;

        System.out.println("\nTRUTH TABLE");

        System.out.println("P\tQ\tResult");

        for (int i = 0; i < 4; i++) {

            P = (i & 2) != 0;
            Q = (i & 1) != 0;

            boolean result = false;

            switch (statement) {

                case "if p then q":
                    result = implication(P, Q);
                    break;

                case "p and q":
                    result = P && Q;
                    break;

                case "p or q":
                    result = P || Q;
                    break;

                case "not p":
                    result = !P;
                    break;

                case "p if and only if q":
                    result = P == Q;
                    break;

                default:
                    System.out.println("Invalid statement!");
                    sc.close();
                    return;
            }

            System.out.println(
                (P ? "T" : "F") + "\t" +
                (Q ? "T" : "F") + "\t" +
                (result ? "T" : "F")
            );

            if (result)
                trueCount++;
            else
                falseCount++;
        }

        System.out.println("\nFINAL CONCLUSION");

        if (trueCount == 4)
            System.out.println("TAUTOLOGY");
        else if (falseCount == 4)
            System.out.println("CONTRADICTION");
        else
            System.out.println("CONTINGENCY");

        sc.close();
    }
}
