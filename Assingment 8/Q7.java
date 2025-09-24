class Test{
    public static void main(String args[]){
        int arr[][] = {
            {1,2,3,4},
            {3,1,2,6},
            {8,9,0,1},
        };
        
        for(int r=0; r<arr.length; r++){
            int maximum = arr[r][0];
            int minimum = arr[r][0];
            for(int c=1; c<arr[r].length; c++){
                if(arr[r][c]>maximum){
                    maximum = arr[r][c];
                } 
             if(arr[r][c]<minimum) {
                     minimum = arr[r][c];
                }

            } System.out.println("maximum "+maximum);
            System.out.println("minimum " +minimum);
        }
    }
}