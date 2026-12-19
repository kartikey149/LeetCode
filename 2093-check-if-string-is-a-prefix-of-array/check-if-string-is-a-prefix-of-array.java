class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        StringBuilder sb=new StringBuilder();
        int count=0;
        String check=words[count];
        while(i<s.length()){
            
            
                sb.append(s.charAt(i++));
                if(sb.toString().equals(check)){
                    ++count;
                
                if(count<words.length){
                    check=words[count];
                }
                else if(count>words.length){
                    return false;
                }
                
                sb.setLength(0);
                }
            
        }
        System.out.println(sb.toString()+check);
        return sb.length()==0  ;
    }
}