import java.io.IOException;
class Demo{
    static void ioException() throws IOException{
        throw new IOException();
    }
    static void arithmeticException(){
        throw new ArithmeticException();
    }
}
class Test{
    public static void main(String args[]){
        try{
            Demo.ioException();
        }
        catch(IOException e){
            e.printStackTrace();
        }
        Demo.arithmeticException();
    }
}
