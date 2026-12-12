class Solution {
    public boolean checkValidString(String s) {

        Stack<Integer> validPar = new Stack<>();
        Stack<Integer> asterisk = new Stack<>();

        int n = s.length();

      for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(') validPar.push(i);
            if(s.charAt(i) == '*') asterisk.push(i);
            if(s.charAt(i) == ')'){
                if(!validPar.isEmpty()) 
                    validPar.pop();
                else if(!asterisk.isEmpty()) 
                    asterisk.pop();
                else 
                    return false;
            }
        }
        
        while(!validPar.isEmpty() && !asterisk.isEmpty()){
            if(validPar.peek() > asterisk.peek()) return false;
            
            validPar.pop(); asterisk.pop();
        }
        
        return validPar.isEmpty();

    }
}