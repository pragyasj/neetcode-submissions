class Solution {
    public boolean isAnagram(String s, String t) {

     if(s.length() != t.length())
            return false;

    
    // char[] arr1 = s.toCharArray();
    // char[] arr2 = t.toCharArray();

    // Arrays.sort(arr1);
    // Arrays.sort(arr2);
        
    //     for(int i=0; i<arr1.length; i++){
    //         if(arr1[i] != arr2[i])
    //             return false;
    //     }

    //     return true;

        HashMap<Character, Integer> s1 = new HashMap<>();
       // HashMap<Character, Integer> t1 = new HashMap<>();

        for (char c : s.toCharArray()){
            s1.put(c, s1.getOrDefault(c, 0)+1);
        }

        for(char c : t.toCharArray()){
            if(!s1.containsKey(c) || s1.get(c) == 0){
                return false;
            }
            s1.put(c, s1.get(c)-1);

        }
        
        return true;
    }
}
