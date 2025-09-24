class Test{
    public static void main(String args[])
    {
        int arr [] = {10,7,15,8,9};
        
        for(int i=0; i<arr.length; i++){
            for (int j=i+1; j<arr.length; j++){
                int temp;
                if (arr[i] > arr[j]){
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
        
                }
            }  System.out.println(arr[i]);
        }
    }
}