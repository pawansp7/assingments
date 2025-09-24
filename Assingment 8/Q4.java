class  Test{
    public static void main(String args[]){

        int arr[][] = {
            {10,20,30},
            {40,50,60},
            {70,80,90},
        };
        for (int r=0; r<2; r++){
            for (int c=1; c<3; c++){
                if (c>r){
                    System.out.println("Elements "+arr[r][c]);
                }
            }
        }
    }
}