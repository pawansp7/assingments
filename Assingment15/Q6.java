//"H3e2llo1" → 3+2+1=6

class Test{
    public static void main(String args[]){
        String s = "H3e2llo1";
        int sum = 0;

        char[] ch = s.toCharArray();

        for(char el : ch){
            if(Character.isDigit(el)){
                sum += Character.getNumericValue(el);
            }
        }
        System.out.println(sum);
    }
}