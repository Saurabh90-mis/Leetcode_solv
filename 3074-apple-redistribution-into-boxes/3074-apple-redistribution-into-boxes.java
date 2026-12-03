class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum =0;
        int n = capacity.length-1;
        for (int i = 0; i < apple.length; i++) {
        sum += apple[i];
        }
        Arrays.sort(capacity);
        int count=0;
        while(sum>0 && n>=0){
            sum -=capacity[n];
            count++;
            n--;
        }
        return count;

    }
}