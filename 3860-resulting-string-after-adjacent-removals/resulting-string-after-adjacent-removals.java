class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>(); 
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else{
                if(Math.abs((int)s.charAt(i)-(int)st.peek())==1){
                    st.pop();
                }
                else if(st.peek()=='a' && s.charAt(i)=='z' ){
                    st.pop();
                }
                else if(st.peek()=='z' && s.charAt(i)=='a'){
                    st.pop();
                }
                else{
                    st.push(s.charAt(i));
                }

            }
        }
        StringBuilder sb=new StringBuilder();
        for(Character c:st){
            sb.append(c);
        }
        return sb.toString();
    }
}