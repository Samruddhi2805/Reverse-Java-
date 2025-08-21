import java.util.* ;
public class rev
{
public static void main(String args[])
{
int n,k,rev=0;
Scanner scan=new Scanner(System.in);
System.out.println("Enter digits=");
n=scan.nextInt();

while(n!=0)
{
k=n%10;
rev=rev*10+k;
n=n/10;
}
System.out.println("Reversed Digits are= " + rev );
}
}