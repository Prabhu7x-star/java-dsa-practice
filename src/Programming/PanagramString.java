package Programming;

class PanagramString {
    public static void main(String[] args) {
        String s = "abcdefghijklmnopqrstuvwxy";
        s = s.toLowerCase();
        boolean isPangram = true;
        for(char ch = 'a'; ch <= 'z'; ch++) {
            if(!s.contains(ch +"")) {
                isPangram = false;
                break;
            }
        }
        if(isPangram)
            System.out.println("Pangram");
        else
            System.out.println("Not Pangram");
    }
}

