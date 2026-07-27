public class Triangle{
    public static void main(String[] args) {
        System.out.println("main method");
        int a=3, b=5, c=7;
        if(a+b>c && b+c>a && a+c>b){
            if(a==b && b==c){
                System.out.println("abc is a equialiterl triangle ");
            }else if(a==b || b==c || c==a){
                System.out.println(" abc is a isoscales triangle ");
            }else {
                System.out.println(" abc is a scalene triangle ");
            }
        }else{
            System.out.println(" abc is not a traingle ");
        }
    }
}