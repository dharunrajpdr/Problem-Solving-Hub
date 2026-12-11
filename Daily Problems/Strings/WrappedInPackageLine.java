class Main {
    public static void main(String[] args) {
        String s="1a2b3555c4d5";
        int count=0;
        for(int i=1;i<s.length()-1;i++){
            if(Character.isDigit(s.charAt(i-1)) && Character.isDigit(s.charAt(i+1)) && Character.isLetter(s.charAt(i))){
                count++;
            }
        }
        System.out.println(count);
    }
}
