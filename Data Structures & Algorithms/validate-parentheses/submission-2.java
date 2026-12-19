class Solution {
    public boolean isValid(String s) {

        Stack<Character> para = new Stack<>();

        for(char ch : s.toCharArray()){

            if(ch == '{' || ch == '[' || ch == '('){
                para.push(ch);
            }else if(ch == '}' || ch == ']' || ch == ')'){

                  if(para.isEmpty()) {
                    return false;
                  }

                if(ch == '}' && para.peek() != '{' ||
                ch == ']' && para.peek() != '[' ||
                ch == ')' && para.peek() != '(' 
                ) return false;
                else {
                    para.pop();
                }
            
            }

        }
        return para.isEmpty();
    }
}
