class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            if(sb.length() > 0){
                char top = sb.charAt(sb.length() - 1);

                if(Math.abs(top-c) == 25 || Math.abs(top-c) == 1){
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
        
    }
}