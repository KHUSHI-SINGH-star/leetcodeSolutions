class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int num : asteroids) {
            boolean alive = true;
            while(alive && !st.isEmpty() && num < 0 && st.peek() > 0) {
                int n = st.peek();
                if (n < -num) {
                    st.pop();
                } else if (n == -num) {
                    st.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }
            if (alive) {
                st.push(num);
            }
        }
        int[] res = new int[st.size()];
        for (int i = st.size()-1; i >= 0; i--) {
            res[i] = st.pop();
        }
        return res;
    }
}