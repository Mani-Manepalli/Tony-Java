//Swastik pattern
public class conditionpattern {
    public static void main(String[] args) {
        int row, col,n=7,mid=(n/2)+1;
        for(row=1;row<=n;row++){
            for(col=1;col<=n;col++){
                if((row==mid) || (col==mid) || (row==1 && col<mid) || (row==n && col>mid) || (col==1 && row>mid) || (col==n && row<mid)){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
