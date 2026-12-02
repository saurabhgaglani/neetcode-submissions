class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] ordered = new int[n][2];
        Stack<Float> stack = new Stack<>();
        float[] times = new float[n];

        for(int i = 0; i < n; i++){
            ordered[i][0] = position[i];
            ordered[i][1] = speed[i];
        }
        Arrays.sort(ordered, Comparator.comparingInt(row -> -row[0]));

        for(int i = 0; i < n; i++){
            times[i] = (float) (target - ordered[i][0])/ordered[i][1];
        }
        stack.push(times[0]);
        int groups = 1;
        for(float i : times){
            if(i <= stack.peek()){
                continue;
            }
            stack.push(i);
            groups++;
        }

        return groups;
    }
}
