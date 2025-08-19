public class pat1 { 
    public static void main(String cherry[]) {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            for(int j=n-i;j>=0;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }
        for (int i = n; i >= 1; i--) {
            for(int j=n-i;j>=0;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }
    }
}
