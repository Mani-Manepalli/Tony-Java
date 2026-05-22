public class pattern2 {
    public static void main(String args[]){
        int n=5,st=1;
        for(int i = 1;i<=n;i++){
            for(int j=1;j<=st;j++){
                System.out.print("*");
            }
            st += 1;
            System.out.println("");
        }
    }
}
