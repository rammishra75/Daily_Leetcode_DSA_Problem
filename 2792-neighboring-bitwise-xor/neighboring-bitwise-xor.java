class Solution {
    public boolean doesValidArrayExist(int[] derived) {
        int n = derived.length;
        if (n == 1) {
            return derived[0] == 0;
        }
        
        int[] ori = new int[n];
        if (derived[n - 1] == 1) {
            ori[n - 1] = 0;
            ori[0] = 1;
        }
        // Note: if derived[n - 1] == 0, both ori[n - 1] and ori[0] stay 0 by default
        
        for (int i = n - 2; i > 0; i--) {
            ori[i] = ori[i + 1] ^ derived[i];
        }
        
        return (ori[0] ^ ori[1]) == derived[0];
    }
}
