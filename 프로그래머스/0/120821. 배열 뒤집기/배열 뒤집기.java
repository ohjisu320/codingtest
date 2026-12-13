import java.util.*;

class Solution {
    public int[] solution(int[] num_list) {
        List<Integer> answerList = new ArrayList<>();
        
        for (int i = 0; i < num_list.length; i++) { answerList.add(num_list[i]);}
        
        Collections.reverse(answerList);
 
        return answerList.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}