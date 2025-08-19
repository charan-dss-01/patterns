public class ZigZagPattern {
    public static void main(String[] args) {
        int n = 9; 
        int rows = 3; 

        for (int i = 1; i <= rows; i++) { 
            for (int j = 1; j <= n; j++) { 
                
                if ((i == 1 && j % 4 == 2) || 
                    (i == 2 && j % 2 == 0) || 
                    (i == 3 && j % 4 == 0)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); 
        }
    }
}
