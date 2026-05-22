public class numpattern1 {
    public static void main(String[] args) {
        int i,j,n=3,sp=0,num=3;
        for(i=1;i<=n;i++){
            int x=n;
            for(j=1;j<=sp;j++){
                System.out.print(" ");
            }
            for(j=1;j<=num;j++){
                System.out.print(x);
                x--;
            }
            sp+=1;
            num-=1;
            System.out.println();
        }
    }
}
