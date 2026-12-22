class Solution {

    public String encode(List<String> strs) {
        String cumulative = "";
        for (int i = 0; i < strs.size(); i++) {
            String curr = strs.get(i) + "é";
            cumulative = cumulative.concat(curr); // concats "word " etc 
        }
        return cumulative;
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        String singleton = "";
        for (int i = 0; i < str.length(); i++) {
            String curr = String.valueOf(str.charAt(i));
            if (curr.equals("é")) { // if we see a space, a word has ended
                decoded.add(singleton + ""); // append the word
                singleton = ""; // reset for the next word
                continue;
            }
            singleton = singleton.concat(curr); // word continues
        }
        return decoded;
    }
}