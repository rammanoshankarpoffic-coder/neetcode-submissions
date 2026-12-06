class Solution {
    public List<String> stringMatching(String[] words) {
        ArrayList<String> li = new ArrayList<>();
        HashSet<String> set = new HashSet<>();
        for(int i  = 0;i<words.length;i++){
            for(int j = i+1;j<words.length;j++){
                if(words[i].contains(words[j])){
                    set.add(words[j]);
                }
                else if(words[j].contains(words[i])){
                    set.add(words[i]);
                }

            }
        }
        for(String s : set){
            li.add(s);
        }
        return li;
        
    }
}