class Solution {
    public int minBitFlips(int start, int goal) {
        int ans=start^goal;
        int flips=0;
        for (int bit=0;bit<32;bit++){
            flips+=(ans&1);
            ans>>=1;
        }return flips;
    }
}