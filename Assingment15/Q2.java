 //"1,2,3,4,5,6,7,8,9,10" sum of this string;

 class Test{
     public static void main(String args[]){
        String s = "1,2,3,4,5,6,7,8,9,10";
        String[] arr = s.split(",");
        int sum = 0;

        for(int i=0; i<arr.length; i++){
            sum += Integer.parseInt(arr[i]);
            // sum += x;

        }
        System.out.println(sum);
     }
 }