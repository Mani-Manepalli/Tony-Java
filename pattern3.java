public class pattern3 {
    public static void main(String args[]){
        int i,j,n=5,st=5;
        for(i = 1 ; i <= n ; i++){
            for(j = 1 ; j <= st ; j++){
                System.out.print("*");
            }
            st -= 1;
            System.out.println("");
        }
    }
}
