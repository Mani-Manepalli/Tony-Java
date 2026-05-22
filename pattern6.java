public class pattern6 {
    public static void main(String[] args) {
        int i,j,n=3,sp=0,st=5;
        for(i=1;i<=n;i++){
            for(j=1;j<=sp;j++){
                System.out.print(" ");
            }
            for(j=1;j<=st;j++){
                System.out.print("*");
            }
            st-=2;
            sp+=1;
            System.out.println();
        }
    }
}
