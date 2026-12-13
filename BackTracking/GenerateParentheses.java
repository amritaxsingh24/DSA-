/*
Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.

 

Example 1:

Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]
Example 2:

Input: n = 1
Output: ["()"]
 

Constraints:

1 <= n <= 8
*/




class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(n,0, 0, "", ans);
        return ans;
    }
     void solve(int n, int open, int close, String current, List<String> ans){

        if(open == n && close == n){
            ans.add(current);
            return;
        }

        if(open < n){
            solve(n, open + 1, close, current + "(", ans);
        }

        if(close < open){
            solve(n, open, close + 1, current + ")", ans);
        }
    }
}
