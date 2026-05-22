public class pattern5 {
    public static void main(String[] args) {
        int i,j,n=3,sp=n-1,st=1;
        for(i=1;i<=3;i++){
            for(j=1;j<=sp;j++){
                System.out.print(" ");
            }
            for(j=1;j<=st;j++){
                System.out.print("*");
            }
            sp-=1;
            st+=1;
            System.out.println();
        }
    }
}
