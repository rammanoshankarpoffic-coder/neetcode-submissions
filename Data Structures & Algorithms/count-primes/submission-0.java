class Solution {
    public int countPrimes(int n) {
        if(n<2) return 0;
        boolean[] arr = new boolean[n];
        int pc = 0;
        for(int i = 2;i<n;i++){
            if(!arr[i]){
                pc++;
                for(long mult = (long) i*i;mult<n;mult+=i){
                    arr[(int)mult] = true;
                }
            }
        }
        return pc;
        
    }
}