import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner; // import i keyword  java.util is package and util is subpackage that contains the Scanner class, which is used for reading input from various sources, including user input from the console. The Scanner class provides methods to read different types of data, such as strings, integers, and more. In this code snippet, it is used to read a string of parentheses from the user.

class LongestValidparenthesis {
    public int longestValidParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1); // Base index before the string starts
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    // Unmatched ')': becomes the new base boundary
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        LongestValidparenthesis solution = new LongestValidparenthesis();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string of parentheses: ");
        String testString = scanner.nextLine();

        int result = solution.longestValidParentheses(testString);
        System.out.println("Longest valid parentheses length: " + result);
    }
}