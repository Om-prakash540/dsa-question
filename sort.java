public class sort {
    public static boolean isSorted(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr1 = {6, 4, 5, 3, 2, 1};
        int[] arr2 = {9, 3, 2, 4, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 5};
        int[] arr4 = {};
        int[] arr5 = null;
        System.out.println("is arr1 sorted: " + isSorted(arr1));
        System.out.println("is arr2 sorted: " + isSorted(arr2));
        System.out.println("is arr3 sorted: " + isSorted(arr3));
        System.out.println("is arr4 sorted: " + isSorted(arr4));
        System.out.println("is arr5 sorted: " + isSorted(arr5));
        
    }
}




