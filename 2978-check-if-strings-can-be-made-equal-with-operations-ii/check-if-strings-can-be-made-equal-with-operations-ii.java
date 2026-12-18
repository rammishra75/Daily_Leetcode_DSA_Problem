class Solution {
    public boolean checkStrings(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if(n1 != n2) return false;
        int[] odd = new int[26];
        int[] even = new int[26];
        for(int i = 0; i < n1; i += 2){
            even[s1.charAt(i) - 'a']++;
        }
        for(int i = 1; i < n1; i += 2){
            odd[s1.charAt(i) - 'a']++;
        }
        for(int i = 0; i < n2; i += 2){
            int ind = s2.charAt(i) - 'a';
            even[ind]--;
            if(even[ind] < 0) return false;
        }
        for(int i = 1; i < n2; i += 2){
            int ind = s2.charAt(i) - 'a';
            odd[ind]--;
            if(odd[ind] < 0) return false;
        }
        return true;
    }
}