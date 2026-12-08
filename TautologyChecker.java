
import java.util.*;

public class TautologyChecker {

    static String expression;
    static Set<Character> variables = new TreeSet<>();

    // Evaluate logical expression
    static boolean evaluate(String exp, Map<Character, Boolean> values) {

        exp = exp.replace(" ", "");

        // Remove outer parentheses
        while (exp.startsWith("(") && exp.endsWith(")")) {
            int count = 0;
            boolean valid = true;

            for (int i = 0; i < exp.length() - 1; i++) {
                if (exp.charAt(i) == '(') count++;
                if (exp.charAt(i) == ')') count--;

                if (count == 0) {
                    valid = false;
                    break;
                }
            }

            if (valid) exp = exp.substring(1, exp.length() - 1);
            else break;
        }

        // Find lowest precedence operator
        String[] operators = {"<->", "->", "|", "&"};

        for (String op : operators) {
            int index = findOperator(exp, op);

            if (index != -1) {
                String left = exp.substring(0, index);
                String right = exp.substring(index + op.length());

                boolean a = evaluate(left, values);
                boolean b = evaluate(right, values);

                switch (op) {
                    case "&": return a && b;
                    case "|": return a || b;
                    case "->": return !a || b;
                    case "<->": return a == b;
                }
            }
        }

        // NOT operator
        if (exp.startsWith("!")) {
            return !evaluate(exp.substring(1), values);
        }

        // Variable
        if (exp.length() == 1 && Character.isLetter(exp.charAt(0))) {
            return values.get(exp.charAt(0));
        }

        throw new IllegalArgumentException("Invalid expression: " + exp);
    }

    // Find operator outside parentheses
    static int findOperator(String exp, String op) {

        int count = 0;

        for (int i = exp.length() - op.length(); i >= 0; i--) {

            char c = exp.charAt(i);

            if (c == ')') count++;
            else if (c == '(') count--;

            if (count == 0 && exp.startsWith(op, i)) {
                return i;
            }
        }

        return -1;
    }

    // Collect variables
    static void collectVariables(String exp) {
        for (char c : exp.toCharArray()) {
            if (Character.isLetter(c)) {
                variables.add(c);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter logical expression:");
        System.out.println("Example: (P&Q)->P");

        expression = sc.nextLine().replace(" ", "");

        collectVariables(expression);

        List<Character> vars = new ArrayList<>(variables);

        int n = vars.size();
        int rows = 1 << n;

        boolean allTrue = true;
        boolean allFalse = true;

        System.out.println("\nTRUTH TABLE:");

        for (char v : vars) {
            System.out.print(v + "\t");
        }

        System.out.println("Result");

        for (int i = 0; i < rows; i++) {

            Map<Character, Boolean> values = new HashMap<>();

            for (int j = 0; j < n; j++) {

                boolean value = (i & (1 << (n - j - 1))) != 0;

                values.put(vars.get(j), value);

                System.out.print((value ? "T" : "F") + "\t");
            }

            boolean result = evaluate(expression, values);

            System.out.println(result ? "T" : "F");

            allTrue &= result;
            allFalse &= !result;
        }

        System.out.println("\nFINAL RESULT:");

        if (allTrue) {
            System.out.println("TAUTOLOGY");
        }
        else if (allFalse) {
            System.out.println("CONTRADICTION");
        }
        else {
            System.out.println("CONTINGENCY");
        }

        sc.close();
    }
}
