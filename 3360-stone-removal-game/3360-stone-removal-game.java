class Solution {
    public boolean canAliceWin(int n) {
        int take = 10;
        boolean alice = true;
        while(n>=0 && take>=0){
            if(n>=take){
                n-=take;
                take--;
                alice = !alice;
            } else{
                alice = !alice;
                break;
            }
        }
        return alice;
    }
}