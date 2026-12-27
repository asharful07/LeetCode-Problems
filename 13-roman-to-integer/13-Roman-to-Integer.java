class Solution {
    public int romanToInt(String s) {
        
        Map<Character, Integer> map = new HashMap<>();

        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        char ch[] = s.toCharArray();
        int last = s.length()-1;
        int number = 0;
        for (int c = 0; c <last ; c++) {
int curr = map.get(ch[c]);
int next = map.get(ch[c+1]);
            if(curr<next){
                number-=curr;
            }else {
                number+=curr;
            }
        }
        number += map.get(ch[last]);
    return number;
    }
    
}