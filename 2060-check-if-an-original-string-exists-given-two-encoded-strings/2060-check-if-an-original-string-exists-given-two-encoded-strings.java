class Solution {
    Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        memo = new Boolean[n+1][m+1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    public boolean dfs(String s1, String s2, int i, int j, int diff) {
        int offset = 1000;
        if(memo[i][j][diff + offset] != null) return memo[i][j][diff + offset];

        int n = s1.length();
        int m = s2.length();

        if(i == n && j == m && diff == 0) return true;

        if(i == n && diff < 0) { memo[i][j][diff + offset] = false; return false; }
        if(j == m && diff > 0) { memo[i][j][diff + offset] = false; return false; }

        if(i < n && Character.isDigit(s1.charAt(i))) {
            int k = 0;
            for(int t=i; t<n && Character.isDigit(s1.charAt(t)); t++) {
                k = k * 10 + (s1.charAt(t) - '0');
                if(dfs(s1, s2, t+1, j, diff+k)) { memo[i][j][diff + offset] = true; return true; }
            }
        }

        if(j < m && Character.isDigit(s2.charAt(j))) {
            int k = 0;
            for(int t=j; t<m && Character.isDigit(s2.charAt(t)); t++) {
                k = k * 10 + (s2.charAt(t) - '0');
                if(dfs(s1, s2, i, t+1, diff-k)) { memo[i][j][diff + offset] = true; return true; }
            }
        }

        if(j < m && Character.isLetter(s2.charAt(j)) && diff > 0) {
            if(dfs(s1, s2, i, j+1, diff-1)) { memo[i][j][diff + offset] = true; return true; }
        }

        if(i < n && Character.isLetter(s1.charAt(i)) && diff < 0) {
            if(dfs(s1, s2, i+1, j, diff+1)) { memo[i][j][diff + offset] = true; return true; }
        }

        if(diff == 0 && i < n && j < m && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
            if(s1.charAt(i) == s2.charAt(j)) {
                if(dfs(s1, s2, i+1, j+1, 0)) { memo[i][j][diff + offset] = true; return true; }
            }
        }

        memo[i][j][diff + offset] = false;
        return false;
    }
}