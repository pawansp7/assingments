//1 "1 2 3 4 5 6 7 8 9 10"

class Test{
    int sum = 0;
    public static void main(String args[]){
        String s = "1 2 3 4 5 6 7 8 9 10";
       String[] arr = s.split(" ");
       int sum = 0;

       for(int i=0; i<arr.length; i++){
        sum += Integer.parseInt(arr[i]);
       }
       System.out.println(sum);
    }
}