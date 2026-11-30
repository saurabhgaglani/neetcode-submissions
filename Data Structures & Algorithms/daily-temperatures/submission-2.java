class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();

        stack.push(0);

        for(int i = 1; i < n; i++){
            if(temperatures[i] > temperatures[stack.peek()]){
                while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                    ans[stack.peek()] = i - stack.peek();
                    stack.pop();
                }
                stack.push(i);
            }
            else{
                stack.push(i);
            }
        }
        return ans;
    }
}
