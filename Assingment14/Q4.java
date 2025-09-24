class Test{
    public static void main(String args[]){
        try{
            String s = null;
            s.length();
        }
        catch(NullPointerException e){
            e.printStackTrace();
        }
    }

}