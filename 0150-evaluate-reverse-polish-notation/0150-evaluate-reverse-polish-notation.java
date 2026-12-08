import java.util.Stack;

class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> st = new Stack<>();

        for (String s : tokens) {

            if (s.equals("+") || s.equals("-") ||
                s.equals("*") || s.equals("/")) {

                int b = st.pop();
                int a = st.pop();

                switch (s) {
                    case "+":
                        st.push(a + b);
                        break;

                    case "-":
                        st.push(a - b);
                        break;

                    case "*":
                        st.push(a * b);
                        break;

                    case "/":
                        st.push(a / b);
                        break;
                }

            } else {
                st.push(Integer.parseInt(s));
            }
        }

        return st.pop();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna