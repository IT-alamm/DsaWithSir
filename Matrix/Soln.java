public class Soln {

    public static int[][] addMatrix(int a[][], int b[][]) {
        int rows = a.length;
        int colns = a[0].length;
        int sum[][] = new int[rows][colns];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < colns; j++) {
                sum[i][j] += a[i][j] + b[i][j];
            }
        }

        // for(int i = 0; i<a.length; i++){
        // for(int j = 0; j<colns; j++){
        // System.out.print(sum[i][j]+ " ");
        // }
        // System.out.println();
        // }
        return sum;
    }

    public static int[][] transposeMatrix(int a[][]) {
        int rows = a.length;
        int colns = a[0].length;

        int transpose[][] = new int[rows][colns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < colns; j++) {
                transpose[i][j] = a[j][i];
            }
        }
        return transpose;
    }

    public static int[][] multiplyMatrix(int a[][], int b[][]) {
        int rowA = a.length;
        int colnA = a[0].length;

        int rowB = b.length;
        int colnB = b[0].length;

        if (rowA != colnB) {
            System.out.println("Multiplication is not possible...");
        }

        int product[][] = new int[rowA][colnB];

        for (int i = 0; i < rowA; i++) {
            for (int j = 0; j < colnB; j++) {
                for (int k = 0; k < colnA; k++) {
                    product[i][j] += a[i][k] * b[k][j];
                }

            }
        }

        return product;

    }

    public static boolean isComapara(int a[][], int b[][]) {
        int rows = a.length;
        int colns = a[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < colns; j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int diagonalSum(int a[][]) {

        int rows = a.length;
        int sum = 0;

        for (int i = 0; i < rows; i++) {
            sum += a[i][i];
        }

        return sum;
    }

    public static void printPattern(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i == j || i + j == n - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }

            }
            System.out.println();

        }

    }

    public static void printPattern1(int n) {
        int end = n;
        for (int i = 0; i < n; i++) {
            int start = i;
            
            for (int j = 0; j < n; j++) {
                if (j == start || j == end) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
            end--;
        }
        
    }

    public static void rotateMatrix(int a[][]){
        int rows = a.length;
        int colns = a[0].length;

       int transpose[][] = new int[rows][colns];
        for(int i = 0; i<a.length; i++){
            for(int j = 0; j<a[0].length; j++){
                transpose[i][j] = a[j][i];
            }
        }

        for(int i = 0; i<rows; i++){
            int start = 0; int end = rows - 1;
            while(start<end){
                int temp = transpose[i][start];
                transpose[i][start] = transpose[i][end];
                transpose[i][end] = temp;
                start++;
                end--;
            }
        }

        for (int[] row : transpose) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void matrixSearch(int a[][], int target){
        for(int i = 0; i<a.length; i++){
            for(int j = 0; j<a[i].length; j++){
                if(a[i][j] == target){
                    System.out.println("Element found at ("+i+ " , " + j + ")");
                    return;
                }
            }
        }
        System.out.println("Element not  found ");
    }

    public static void main(String[] args) {
        int a1[][] = {
                { 1, 2 },
                { 2, 1 },
        };
        int a2[][] = {
                { 1, 2, 4 },
                { 2, 1, 5 },
        };

        // addMatrix(a2, a2);

        // int result[][] = addMatrix(a2, a2);

        // for(int i = 0; i<result.length; i++){
        // for(int j = 0; j<result[0].length; j++){
        // System.out.print(result[i][j]+ " ");
        // }
        // System.out.println();
        // }

        // int transpose[][] = transposeMatrix(a2);

        // for (int i = 0; i < transpose.length; i++) {
        // for (int j = 0; j < transpose[0].length; j++) {
        // System.out.print(transpose[i][j] + " ");
        // }
        // System.out.println();
        // }

        // int product[][] = multiplyMatrix(a2, a2);

        // for (int i = 0; i < product.length; i++) {
        // for (int j = 0; j < product[0].length; j++) {
        // System.out.print(product[i][j] + " ");
        // }
        // System.out.println();
        // }

        System.out.println(isComapara(a2, a2));

        // System.out.println(diagonalSum(a2));
        // int n = 6;

        // printPattern(n);
        // printPattern1(n);

        // rotateMatrix(a2);

        matrixSearch(a2, 5);

    }

}
