public class maxelement {
    public static void main(String[] args) {
        int[] arr ={98,67,54,87,45,34};
        int maxElement = arr[0];
        for (int i =1; i< arr.length; i++){
            if ( arr[i]> maxElement) {
                maxElement = arr[i];
                
            }
        }
        System.out.println(maxElement);
    }
    
}
