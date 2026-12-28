class Solution {

    public String encode(List<String> strs) {
        // [len]#str
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            int len = str.length();
            sb.append(len);
            sb.append('#');
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        // 5#Hello5#World
        //  12
        List<String> list = new ArrayList<>();
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            int start = i;
            while (chars[i] != '#') i++;
            // i is at '#'
            int len = Integer.parseInt(str.substring(start, i));
            String word = str.substring(i + 1, i + 1 + len);
            System.out.println(word);
            list.add(word);
            i = i + len;
        }
        return list;
    }

}
