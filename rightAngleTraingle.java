class rightAngleTraingle{
    public static void main(String[] args) {
    for (int i = 1; i <= 5; i++) {
            for(int l=1;l<=i;l++){
                System.out.print(i);
            }
            for(int k=1;k<=5-i;k++){
                System.out.print(" ");
            }
            for(int k=1;k<=5-i;k++){
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            // Move to the next line
            System.out.println();
        }
        for (int i = 5; i >= 1; i--) {
            
            for(int l=1;l<=i;l++){
                System.out.print(i);
            }
            for(int k=1;k<=5-i;k++){
                System.out.print(" ");
            }
            for(int k=1;k<=5-i;k++){
                System.out.print(" ");
            }
             for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            // Move to the next line
            System.out.println();
        }

    }
    
}