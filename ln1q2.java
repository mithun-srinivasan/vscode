import java.util.Scanner;
public class ln1q2{
public static void main(String args[]) {
  Scanner sc = new Scanner(System.in);
  while (True) {
    int num = sc.nextInt();
    if (num==-1) break;
    int c = 0;
    for(int i=0;i<=num;i++){
      if (num%i==0) {
        c++;
      }
    }
  }
if (c==2){
  System.out.println(num,"is a prime");
}
else System.out.println(num,"is not a prime");
sc.close();
 }
}
