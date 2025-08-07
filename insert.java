// import java.util.ArrayList;

// public class insert {
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(10);
//         list.add(20);
//         list.add(30);

//         int k=46;
//         list.add(k); // Insert k at the end of the list
//         System.out.println(list); // Output: [10, 20, 30, 46];
    
// }
// }




//////////////////////////array/////////////////
public class insert{
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};
        int k = 46;
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[arr.length] = k; // Insert k at the end of the new array
            newArr[i] = arr[i];
        }   
        System.out.println(java.util.Arrays.toString(newArr)); // Output: [10, 20, 30, 46]
    }

}
