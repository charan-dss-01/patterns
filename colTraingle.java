public class colTraingle {
    public static void main(String[] args) {
        int n=3;
        int a=1;
        int space=0;
        int arr[][]=new int[n][n];
        for(int col=n-1;col>=0;col--){
            space=n-col-1;
            //System.out.println(space);
            for(int row=0;row<n;row++){
                if(space>0){
                    //System.out.println("space"+space+"row:"+row+"col:"+col+"value:0");
                    arr[row][col]=0;
                    space--;
                }
                else{
                    //System.out.println("space"+space+"row"+row+"col"+col+"value:"+a);
                    arr[row][col]=a;
                    a++;
                }
            }
            System.out.println();
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]==0){
                    System.out.print(" ");
                }
                else{
                    System.out.print(arr[i][j]);
                }
            }
            System.out.println();
        }
    }
}
