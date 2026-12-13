class Solution {
    public boolean isPalindrome(String s) {
        Stack<Character> st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char c = Character.toLowerCase(s.charAt(i));

            if(Character.isLetterOrDigit(c)){
                st.push(c);
            }
        }

        for(int i=0;i<s.length();i++){
            char c = Character.toLowerCase(s.charAt(i));
            if(Character.isLetterOrDigit(c)){
                if(c!=st.pop()){
                    return false;
                }
            }

        }
    return true;
        
    }
}
