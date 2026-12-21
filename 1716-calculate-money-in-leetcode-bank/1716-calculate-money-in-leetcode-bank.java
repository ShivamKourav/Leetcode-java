class Solution {
    public int totalMoney(int n) {
        int sum = 0;
        int mon = 1;
        for(int i = 0; i < n; i++) {
            sum += mon + (i % 7);
            if(i % 7 == 6) {
                mon++;
            }
        }
        return sum;
    }
}