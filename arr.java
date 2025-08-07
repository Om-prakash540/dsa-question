public class arr{
    public static int length;

    public static void main(String[] args) {

int[] arr ={40,65,63,17,54,98,7,89};
        int k = 65;
        int flag = 0;

        for (int i=0; i<arr.length;i++){
            if (arr[i]==k)
            {
                flag =1;
            }
        }
        if (flag == 0)
        {
            System.out.println("not present out"); 
        }
        else{
            System.out.println("present");
    
}
}
}