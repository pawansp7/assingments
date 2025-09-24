class Test{
    public static void main(String args[]){
        int arr[][] = {
            {10,20,31},
            {43,50,60},
            {70,87,90},
        };
       int evensum=0, oddsum=0;
        for (int r=0; r<arr.length; r++){
            for (int c=0; c<arr[r].length; c++){
                if(arr[r][c]%2==0){ 
                    evensum = evensum + arr[r][c];
                } 
                else {
                    oddsum = oddsum + arr[r][c];
                }
                } 
            }
            System.out.println("evensum "+evensum);
                System.out.println("oddsum "+oddsum);
        }
}
