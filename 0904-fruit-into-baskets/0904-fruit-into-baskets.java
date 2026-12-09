class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> map = new HashMap<>();
        if(fruits.length == 0) return 0;
        int k = 2;
        int left = 0;
        int best = 0;
        for(int right = 0; right<fruits.length; right++){
            int i = fruits[right];
            map.put(i, map.getOrDefault(i, 0) + 1);

            while(map.size()>k){
                int j = fruits[left];
                map.put(j, map.get(j) - 1);
                if (map.get(j) == 0) map.remove(j);    
                left++;
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}