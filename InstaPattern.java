public class InstaPattern {
    int  k=1;
    void print(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(k+" ");
                k=(k==0)?1:0;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        InstaPattern ob=new InstaPattern();
        ob.print(5);
    }
}
