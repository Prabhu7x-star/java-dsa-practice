package Programming;

class StringFrequency {
    public static void main(String[] args) {

        String s = "maximum";
        boolean[] visited = new boolean[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (visited[i]) continue;
            char ch = s.charAt(i);
            int count = 1;
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(j) == ch) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.print(ch + "-" + count + " ");
        }
    }
}
