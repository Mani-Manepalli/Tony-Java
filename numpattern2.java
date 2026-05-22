public class numpattern2 {
    public static void main(String[] args) {
        int i,j,n=3,st=n;
        for(i=1;i<=n;i++){
            int num=st;
            for(j=1;j<=st;j++){
                System.out.print(num);
                num--;
            }
            num-=1;
            st-=1;
            System.out.println();
        }
    }
}
