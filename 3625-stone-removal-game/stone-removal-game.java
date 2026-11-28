class Solution {
    public boolean canAliceWin(int n) {
        if(n < 10)return false;
        boolean isAlice = true;
        int count = 10;
        while( n >= count){
            n = n - count;
            count--;
            isAlice = !isAlice;
        }
        return !isAlice;
    }
}