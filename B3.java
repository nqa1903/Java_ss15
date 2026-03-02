import java.util.Stack;

class MedicationProcessChecker {
    private Stack<String> stack = new Stack<>();

    public boolean checkProcess(String[] actions) {
        for (String action : actions) {
            if ("PUSH".equals(action)) {
                stack.push(action);
            } else if ("POP".equals(action)) {
                if (stack.isEmpty()) return false;
                stack.pop();
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public void reset() {
        stack.clear();
    }
}

public class B3 {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] actions1 = {"PUSH", "PUSH", "POP", "POP"};
        System.out.println(checker.checkProcess(actions1));

        checker.reset();

        String[] actions2 = {"PUSH", "POP", "POP"};
        System.out.println(checker.checkProcess(actions2));
    }
}