class Solution {

    public String longestNiceSubstring(String s) {

        int n = s.length();
        String ans = "";

        for(int i = 0; i < n; i++){

            for(int j = i; j < n; j++){

                String sub = s.substring(i, j + 1);

                if(isNice(sub) && sub.length() > ans.length()){
                    ans = sub;
                }
            }
        }

        return ans;
    }

    public boolean isNice(String s){

        HashSet<Character> set = new HashSet<>();

        // Store all characters
        for(char ch : s.toCharArray()){
            set.add(ch);
        }

        // Check both uppercase and lowercase
        for(char ch : s.toCharArray()){

            char lower = Character.toLowerCase(ch);
            char upper = Character.toUpperCase(ch);

            if(!set.contains(lower) || !set.contains(upper)){
                return false;
            }
        }

        return true;
    }
}