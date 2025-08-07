public abstract class sum {
    public static void main(String[] args) {
        int[] arr ={55,67,98,76,22,54};
        int sum = 0;
        int n=arr.length;
        for(int i = 0; i<n; i++){
            sum = sum+arr[i];

        }
       System.out.println(sum);

    }
}
