public class First {
    public static void m1(int n) {
        if (n <= 3) {
            System.out.println("this is a m1()");
            m1(n + 1);
        }
    }

    public static void test(int n) {
        if (n <= 2) {
            System.out.println(n);
            test(n + 1);
            System.out.println(n);
        } else {
            System.out.println("Else block: " + n);
        }
        System.out.println("Outside stmt: " + n);
    }

    public static int getFactorial(int n){
        if(n==0){
          return  1;
    }
    return n*getFactorial(n-1);
}

    public static int getFibbonacii(int n){
        if(n==0 || n==1){
            return n;
        }

        return getFibbonacii(n-2)+getFibbonacii(n-1);
    }

    public static void main(String[] args) {
        System.out.println("Main methods start ");
        m1(1);
        test(1);
        System.out.println("Main methods end ");
       
        int n = 7;
        System.out.println(getFactorial(n));

        System.out.println(getFibbonacii(n));


    }

}
