class Test{
    public static void main(String args[]){
        int arr[][] = {
            {10,20,30},
            {40,50,60},
            {70,80,90},
        };
        for (int r=0; r<arr.length; r++){
            for (int c=0; c<arr[r].length; c++){
                if(c+r==2){
                    System.out.println("element "+arr[r][c]);
                }
                }
            }
        }
    }
