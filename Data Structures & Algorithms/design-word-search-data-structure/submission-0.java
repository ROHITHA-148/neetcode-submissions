class WordDictionary {
    WordDictionary[] children=new WordDictionary[26];
    boolean isEnd=false;

    public WordDictionary() {

    }

    public void addWord(String word) {
      WordDictionary current=this;
      for(char c:word.toCharArray()){
        if(c=='.'){
            return;
        }
      int index=c-'a';
      if(current.children[index]==null){
        current.children[index]=new WordDictionary();
      }
      current=current.children[index];
      }
      current.isEnd=true;
    }

    public boolean search(String word) {
     return dfs(this, word, 0);

    }

    private boolean dfs(WordDictionary current, String word, int position) {

    if (position == word.length()) {
        return current.isEnd;
    }

    char c = word.charAt(position);

    if (c == '.') {
        for (int i = 0; i < 26; i++) {
            if (current.children[i] != null) {
                if (dfs(current.children[i], word, position + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    int index = c - 'a';

    if (current.children[index] == null) {
        return false;
    }

    return dfs(current.children[index], word, position + 1);
}
}
