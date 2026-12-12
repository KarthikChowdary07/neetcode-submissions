class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String str:strs)
        {
            char[] chars=str.toCharArray();
            Arrays.sort(chars);
            String key1=new String(chars);
            map.computeIfAbsent(key1,k->new ArrayList<>()).add(str);

        }
        return new ArrayList<>(map.values());
    }
}
