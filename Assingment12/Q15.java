/* Create a class MathOperation containing method ‘multiply’ to calculate multiplication of
 following arguments.
 two integers
 three float
 all elements of array
 one double and one integer */

 class MathOperation{
    public int multiply(int x, int y){
        return x * y;
    }
    public float multiply(float x, float y, float z){
        return x * y * z;
    }
    public int multiply(int[] x){
        int result = 1;
        for(int el : x){
            result *= el;
        }
        return result;
    }
    public double multiply(double x, int y){
        return x * y;
    }
 }
 class TestMain{
    public static void main(String[] args) {
        MathOperation m = new MathOperation();
        System.out.println(m.multiply(3, 5));
        System.out.println(m.multiply(3.2f, 2f, 1.5f));
        
        int[] x = {1,2,3,4,5};
        System.out.println(m.multiply(x));

        System.out.println(m.multiply(2.5, 2));
    }
 }
