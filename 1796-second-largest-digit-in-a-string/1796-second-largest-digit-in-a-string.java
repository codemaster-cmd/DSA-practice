class Solution {
    public int secondHighest(String s) {
        int first = -1; int second = -1;
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            // check whether digit or not
            if(Character.isDigit(c)){
                int num = c - '0';

                if(num > first){
                    second = first;
                    first = num;
                }else if(num > second && num < first){
                    second = num;
                }
            }
        }

        return second;
        
    }
}