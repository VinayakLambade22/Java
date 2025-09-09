import java.util.*;

public class AlienDictionary { // Leetcode premium and GFG 
    static String alienDictionary( List<String> words ) {
        HashMap<Character,Integer>indegree= new HashMap<>();
        HashMap<Character, ArrayList<Character>> adj= new HashMap<>();
        int n = 26;

        for( char ch = 'a'; ch<='z'; ch++) {
             indegree.put( ch, 0);
             adj.put( ch ,  new ArrayList<Character>() );
        }

        for( int i=0;i<n-1;i++) {
            String s1= words.get(i);
            String s2= words.get(i+1);

            for( int j=0;j< Math.min( s1.length(), s2.length()) ; j++) {
                char ch1= s1.charAt(j);
                char ch2= s2.charAt(j);

                if( ch1!= ch2){
                    //   ch1->ch2
                    adj.get(ch1).add(ch2);  // adj[ch1]= [ch2];
                    indegree.put( ch2, indegree.get(ch2)+1);
                }
            }
        }

        Queue<Character>q= new LinkedList<>();

        for( char ch ='a'; ch<='z'; ch++) {
             if( indegree.get(ch)==0) {
                 q.add( ch );
            }
        }
        String ans="";
        while( q.isEmpty()==false ) {
            char curr = q.remove();
            ans+= curr; 
            for( char conn : adj.get(curr) ) {
                indegree.put( conn , indegree.get(conn)-1);
                 
                if( indegree.get(conn)==0) {
                    q.add( conn );
                }
            }
        }
        
        return ans;
    }
}