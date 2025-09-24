 //"Hello 1 world 2 welcome 3" sum of digits

 class Test{
    public static void main(String args[]){
        String s = "Hello 1 world 2 welcome 3";
        String[] arr = s.split(" ");
        int sum = 0;
    
        for(int i=0; i<arr.length; i++){
         try{
            sum += Integer.parseInt(arr[i]);
            }
            catch(NumberFormatException e){

            }
    }
            System.out.println(sum);    
    }
 }