class Solution {
    
    boolean[] visited;
    int[][] computers;
    int n;
    
    public int solution(int n, int[][] computers) {
        
        this.n = n;
        this.computers = computers;
        
        visited = new boolean[n];
        
        int answer = 0;
        
        for (int i = 0; i < n; i++) {
            
            if (!visited[i]) {
                dfs(i);
                answer++;
            }
        }
        return answer;
    }
    
    void dfs(int cur) {
        visited[cur] = true;
        
        for (int next = 0; next < n; next++) {
            if (computers[cur][next] == 1 & !visited[next]) {
                dfs(next);
            }
        }
    }
}