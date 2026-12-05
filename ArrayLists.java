import java.util.ArrayList;;
public class ArrayLists{

    public static void swaping(ArrayList<Integer>list, int idx1, int idx2){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
         }

    public static void main(String args[]){

        ArrayList<Integer>list = new ArrayList<>();

        //add element
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(12);
        list.add(10);

        int idx1 = 1;
        int idx2 = 3;

        System.out.println(list);

         int element = list.get(2);
         System.out.println(element);

         list.remove(3);
         System.out.println("After removing the elemnnt at index 3 " + list);

         list.set(2,188);
         System.out.println(list);

         System.out.println(list.contains(18));
         System.out.println(list.contains(188));

         list.add(3, 200);
         System.out.println(list);

         System.out.println(list.size());

         for(int i =0; i< list.size(); i++){
            System.out.print(list.get(i) + " ");
         }

         System.out.println();

         //Printing reverse of an arraylist
         for(int i = list.size()-1; i>=0 ; i--){
            System.out.print(list.get(i) + " ");
         }

         System.out.println();

         int max = Integer.MIN_VALUE;
         for(int i =0; i<list.size(); i++){
            if(max < list.get(i)){
                max = list.get(i);
            }
         }

         System.out.println("Maximum elemnet in the arraylist is : " + max);

         
         swaping(list, idx1, idx2);
         System.out.println("After swaping " + list);


         //swaping of 2 elements in an arraylists
         
    }
}