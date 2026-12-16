class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        
        int top = 0;
        int popInd = 0;

        for (int val : pushed) {
            pushed[top] = val;
            top++;

            while (top > 0 && pushed[top - 1] == popped[popInd]) {
                top--;
                popInd++;
            }
        }

        return top == 0;

    }
}