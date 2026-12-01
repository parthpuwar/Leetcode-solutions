
class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        for (String op : operations) {

            if (op.equals("+")) {

                int top = st.pop();
                int newScore = st.peek();

                int sum = top + newScore;

                st.push(top);
                st.push(sum);
            }

            else if (op.equals("D")) {

                st.push(st.peek() * 2);

            }

            else if (op.equals("C")) {

                st.pop();

            }

            else {

                st.push(Integer.parseInt(op));

            }
        }

        int total = 0;

        while (!st.isEmpty()) {
            total += st.pop();
        }

        return total;
    }
}