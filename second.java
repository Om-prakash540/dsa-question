import java.util.Scanner;
class second
{
    public static void main(String[] args) {
        {
            int n,num,r,rev=0;
            Scanner ob=new Scanner(System.in);
            System.out.print("Enter a number");
            n=ob.nextInt();
            num=n;
            while(n!=0)
            {
                r=n%10;
                rev=rev*10+r;
                n=n/10;
            }
            if(num==rev)
            System.out.print("Palindrome number");
            System.out.print("not Palindrome");
            }
        }
}
