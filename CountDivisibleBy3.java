public class CountDivisibleBy3 {

    public static int countDivisibleBy3(int[] arr) {
        int count = 0;
        for (int num : arr) {
            if (num % 3 == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12};
        int divisibleCount = countDivisibleBy3(arr);
        System.out.println("Number of elements divisible by 3: " + divisibleCount); // Output: 4
    }
}
