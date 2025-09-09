import java.util.Stack;

public class SimplifyPath { // Leetcode 71
    public String simplifyPath(String path) {
        String[] paths = path.split("/");

        Stack<String> st = new Stack<>();

        for(int i=0; i<paths.length; i++){
            String curr = paths[i];
            // System.out.println(curr);

            if(curr.equals("..")){
                if(st.size()>0) st.pop();
            } else if(curr.equals(".") || curr.equals("")){
                // do Nothing
            } else { // folderName
                st.push(curr);
            }
        }

        StringBuilder sb = new StringBuilder();

        while(st.size()>0){
            sb.insert(0,"/"+st.pop());
        }

        if(sb.length() == 0) return "/";

        return sb.toString();
    }
}
