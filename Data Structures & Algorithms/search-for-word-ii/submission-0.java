class TrieNode{
    TrieNode[] children=new TrieNode[26];
    String word=null;
}
class Solution {
    List<String> result=new ArrayList<>();
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root=new TrieNode();
        TrieNode current=root;
        boolean[][] visited= new boolean[board.length][board[0].length];
        for(String word:words){
            for(char c:word.toCharArray()){
                int index=c-'a';
                if(current.children[index]==null){
                    current.children[index]= new TrieNode();
                }
                current=current.children[index];
            }
            current.word=word;
            current=root;
        }
       for(int i=0;i<board.length;i++){
        for(int j=0;j<board[0].length;j++){
        dfs(board,words,i,j,current,visited);
       }}

       return result;
        
    }

    public void dfs(char[][] board, String[] words,int i, int j, TrieNode current, boolean[][] visited){
        char c=board[i][j];
        int index=c-'a';
        if(current.children[index]==null){
            return;
        }
        visited[i][j]=true;
        TrieNode temp=current.children[index];
       if(current.children[index]!=null && i+1<board.length &&!visited[i+1][j]){
         dfs(board,words,i+1,j,temp,visited);
       }
       if(current.children[index]!=null && i-1>=0 && !visited[i-1][j]){    
         dfs(board,words,i-1,j,temp,visited);
       }
       if(current.children[index]!=null && j+1<board[0].length && !visited[i][j+1]){
         dfs(board,words,i,j+1,temp,visited);
       }
       if(current.children[index]!=null && j-1>=0 && !visited[i][j-1]){ 
         dfs(board,words,i,j-1,temp,visited);
       }
       visited[i][j]=false;
       if(temp.word!=null){
         result.add(temp.word);
         temp.word=null;
       }

    }
}
