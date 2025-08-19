public class pattern10 {
    public static void main(String[] args) {
        int par=4;
        int n=2*par;
        for(int row=0;row<=n;row++){
            for(int col=0;col<=n;col++){
                int value=Math.min(Math.min(row,col),Math.min(n-row,n-col));
                System.out.print(value+" ");
            }
            System.out.println();
        }
    }
}
