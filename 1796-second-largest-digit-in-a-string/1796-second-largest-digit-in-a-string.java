class Solution {
    public int secondHighest(String s) {
        
        
        
        int highest = -1;
        int secondHighest = -1;
        
        for(int i=0; i<s.length(); i++){
            int temp = s.charAt(i)-'0';
            
            if(temp < 10 ){
                
                if(temp > highest){
                    
                    secondHighest=highest;
                highest= temp;
                    
                }
                else if(secondHighest < temp && temp<highest){
                    secondHighest=temp;
                }      
            }    
        }
        
        return secondHighest;
        
        
    }
}