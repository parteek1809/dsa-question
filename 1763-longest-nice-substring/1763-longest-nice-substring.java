class Solution {

    public String longestNiceSubstring(String s) {

        int n = s.length();

        int start = 0;
        int maxLen = 0;

        for(int i = 0; i < n; i++){

            boolean[] lower = new boolean[26];
            boolean[] upper = new boolean[26];

            for(int j = i; j < n; j++){

                char ch = s.charAt(j);

                if(Character.isLowerCase(ch)){
                    lower[ch - 'a'] = true;
                }
                else{
                    upper[ch - 'A'] = true;
                }

                if(Arrays.equals(lower, upper)){

                    if(j - i + 1 > maxLen){

                        maxLen = j - i + 1;
                        start = i;
                    }
                }
            }
        }

        return s.substring(start, start + maxLen);
    }
}


// class Solution {

//     public String longestNiceSubstring(String s) {

//         int n = s.length();
//         String ans = "";

//         for(int i = 0; i < n; i++){

//             for(int j = i; j < n; j++){

//                 String sub = s.substring(i, j + 1);

//                 if(isNice(sub) && sub.length() > ans.length()){
//                     ans = sub;
//                 }
//             }
//         }

//         return ans;
//     }

//     public boolean isNice(String s){

//         HashSet<Character> set = new HashSet<>();

//         // Store all characters
//         for(char ch : s.toCharArray()){
//             set.add(ch);
//         }

//         // Check both uppercase and lowercase
//         for(char ch : s.toCharArray()){

//             char lower = Character.toLowerCase(ch);
//             char upper = Character.toUpperCase(ch);

//             if(!set.contains(lower) || !set.contains(upper)){
//                 return false;
//             }
//         }

//         return true;
//     }
// }