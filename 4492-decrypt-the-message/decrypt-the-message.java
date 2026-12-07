class Solution {
    public String decryptMessage(String s) {
        StringBuilder ans = new StringBuilder();
        String[] arr = s.split(" ");
        int n = arr.length;
        
        for (int i = 0; i < n; i++) {
            String str = arr[i];
            int ind = str.indexOf('#');
            int key = Integer.parseInt(str.substring(ind + 1));
            
            for (int j = 0; j < ind; j++) {
                int p = str.charAt(j) - 'a';
                // Add 'a' back and handle keys > 26 safely
                char c = (char) (((p - (key % 26) + 26) % 26) + 'a');
                ans.append(c);
            }
            
            if (i < n - 1) ans.append(" ");
        }
        return ans.toString();
    }
}
