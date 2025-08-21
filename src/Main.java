import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        String[] operations = new String[]{"5", "2", "C", "D", "+"};
        System.out.println(calPoints(operations));

        String[] operations2 = new String[]{"5", "-2", "4", "C", "D", "9", "+", "+"};
        System.out.println(calPoints(operations2));
    }

    public static int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        int sum = 0;

        for (String op : operations) {
            if (op.equals("C")) {
                sum -= stack.pop();
            } else if (op.equals("D")) {
                int val = stack.peek() * 2;
                stack.push(val);
                sum += val;
            } else if (op.equals("+")) {
                int top = stack.pop();
                int next = stack.peek();
                stack.push(top);
                int val = top + next;
                stack.push(val);
                sum += val;
            } else {
                int val = Integer.parseInt(op);
                stack.push(val);
                sum += val;
            }
        }

        return sum;
    }
}