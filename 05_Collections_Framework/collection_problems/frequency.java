public class frequency {
    public static void main(String[] args) {
        String word = "eeeeeeee8";
        int count = 0;
        for(int i = 0;i<word.length();i++){
            if (word.charAt(i) == 'e'){
                count++;
            }
        }
        System.out.println(count);
    }
}
