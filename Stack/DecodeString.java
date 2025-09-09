import java.util.Stack;

public class DecodeString { // Leetcode 394
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(ch != ']'){
                st.push(ch);
            } else {
                // get a string until we see '[' 
                StringBuilder sb = new StringBuilder();
                while(st.size() > 0 && st.peek() != '['){
                    sb.insert(0, st.pop());
                }

                String toRepeat = sb.toString();
                st.pop(); // removing '['

                // get the number before '['
                sb = new StringBuilder();
                while(st.size()>0 && st.peek()>='0' && st.peek()<='9'){
                    sb.insert(0, st.pop());
                }

                int count = Integer.parseInt(sb.toString());
                // repeat the string "count" times and push in stack

                while(count-- > 0){
                    for(int j=0; j<toRepeat.length(); j++){
                        char c = toRepeat.charAt(j);
                        st.push(c);
                    }
                }
            }
        }

        StringBuilder ans = new StringBuilder();

        while(st.size() > 0){
            ans.append(st.pop());
        }

        ans.reverse();
        return ans.toString();
    }
}
