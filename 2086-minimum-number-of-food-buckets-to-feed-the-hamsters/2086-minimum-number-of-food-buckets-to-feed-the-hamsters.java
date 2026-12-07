class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.contains("HHH") || hamsters.startsWith("HH") || hamsters.endsWith("HH") || hamsters.equals("H")){
            return -1;
        }
        int wait=0, res=0, len=hamsters.length();
        for(int i=0; i<len; i++){
            if(hamsters.charAt(i)=='H'){
                wait++;
                if(wait>1){
                    wait--;
                    res++;
                }
                if(i==len-1){
                    res++;
                }
            } else {
                if(wait>0){
                    wait--;
                    res++;
                    if(i+1<len && hamsters.charAt(i+1)=='H'){
                        i++;
                    }
                }
            }
        }
        return res;
    }
}