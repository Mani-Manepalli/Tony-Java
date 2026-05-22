public class numpattern4 {
    public static void main(String[] args) {
        int i,j,n=3,st=1;
        int num=1;
        for(i=1;i<=n;i++){
            for(j=1;j<=st;j++){
                System.out.print(num);
                num++;
            }
            st+=1;
            System.out.println();
        }
    }
}
