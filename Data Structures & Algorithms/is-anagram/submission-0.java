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
        HashMap<Character, Integer> t1 = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            s1.put(s.charAt(i), s1.getOrDefault(s.charAt(i), 0) + 1);
        }

           for(int i=0; i<t.length(); i++){
            t1.put(t.charAt(i), t1.getOrDefault(t.charAt(i), 0) + 1);
        }

        if(s1.equals(t1))
            return true;
        
        return false;


    }
}
