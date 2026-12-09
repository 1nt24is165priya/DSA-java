import java.util.*;
public class ContainerWithMostWater{

    //2 pointer approach - TC = O(n)
    
    public static int StoreWater(ArrayList<Integer>heights){
        int maxWater =0;
        int lp =0;
        int rp = heights.size()-1;

        while(lp<rp){
            //calculate water area
            int ht = Math.min(heights.get(lp),heights.get(rp));
            int width = rp-lp;
            int currWater = ht*width;
             maxWater = Math.max(currWater, maxWater);

            //update pointer
            if(heights.get(lp)<heights.get(rp)){
                lp++;
            }
            else{
                rp--;
            }
        }
return maxWater;
    }

    public static void main(String args[]){
        ArrayList<Integer>heights = new ArrayList<>();
        heights.add(1);
        heights.add(8);
        heights.add(6);
        heights.add(2);
        heights.add(5);
        heights.add(4);
        heights.add(8);
        heights.add(3);
        heights.add(7);

        System.out.println(StoreWater(heights));
       
    }
}