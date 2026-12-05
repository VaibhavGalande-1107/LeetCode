class Solution {
    public String reverseWords(String s) {
        // Approach 1
        // "  hello  world  "
        String trimmedString = s.trim();
        // "hello  world"
        String[] arrStr = trimmedString.split("\\s+");
        //["hello","world"]
        List<String> listStr = Arrays.asList(arrStr);
        //<"hello","world">
        Collections.reverse(listStr);
        //<"world","hello">
        return String.join(" ",listStr);
        // "world hello" 
     }
}