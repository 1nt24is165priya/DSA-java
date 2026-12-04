public class Grid_Ways{
    public static int GridWays(int i, int j, int n,int m){
        //Base Case
        if(i == n-1 && j == m-1){
            return 1;
        }
        else if(i == n || j == n){
            return 0;
        }

        //recursion
        int w1 = GridWays(i+1, j, n, m);
        int w2 = GridWays(i, j+1, n, m);
        return w1+w2;
    }

    public static void main(String args[]){
        int n=3, m=3;
        System.out.println("Toatal number of ways to reach from (0,0) to (n-1, m-1) in n*m Grid is : " + GridWays(0,0, n, m));
    }
}