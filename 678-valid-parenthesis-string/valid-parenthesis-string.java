class Solution {
    public boolean checkValidString(String s) {
      int count=0;
    Stack<Integer> st= new Stack<>();
    Stack<Integer> a = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)=='('){
                st.add(i);
            }
            else if (s.charAt(i)=='*') {
                a.push(i);
            }
            else{

                if(st.isEmpty()) {
                    if(a.isEmpty()){
                        return false;

                    }
                    else
                        a.pop();
                }
                    else
                        st.pop();

                }
            }

        if(st.isEmpty()){
            return true;
        }
        else{
                while(!st.isEmpty()){
                if(!a.isEmpty() && st.peek()<a.peek()){
                    st.pop();
                    a.pop();
                    if(st.isEmpty()){
                        return true;
                    }

                }
                else return false;
                }

        }
        return false;

  
    }
}