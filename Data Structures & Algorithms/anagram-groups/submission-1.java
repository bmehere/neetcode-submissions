class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        // boolean[] b = new boolean[strs.length];
        // List<List<String>> result = new ArrayList<>();

        // for(int i=0; i<strs.length; i++){
        //     if(b[i])
        //       continue;

            // List<String> itrList = new ArrayList<>();
            // itrList.add(strs[i]);

        //     for(int j=i+1; j<strs.length; j++){
        //        if(isAnagram(strs[i], strs[j])){
        //         b[j] = true;
        //         itrList.add(strs[j]);
        //        }   
        //     }

        //     result.add(itrList);


        // }

        Map<String, List<String>> result = new HashMap<>();

        for(int i=0; i<strs.length; i++){

            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);

            String key = new String(ch);
            if(!result.containsKey(key)){
                result.put(key, new ArrayList<String>());
            }
            result.get(key).add(strs[i]);
        }


        return new ArrayList<>(result.values());

        
        
    }

    // public boolean isAnagram(String s, String t){

    //     if(s.length() != t.length()){
    //         return false;
    //     }

    //     HashMap<Character, Integer> map1 = new HashMap<>();
    //     HashMap<Character, Integer> map2 = new HashMap<>();

    //     for(int i=0; i<s.length(); i++){  
    //         map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i),0)+1);
    //     }

    //     for(int i=0; i<t.length(); i++){  
    //         map2.put(t.charAt(i), map2.getOrDefault(t.charAt(i),0)+1);
    //     }

    //     return map1.equals(map2);

    // }
}
