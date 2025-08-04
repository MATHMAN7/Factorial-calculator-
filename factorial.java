import java.util.Scanner;
public class factorial {
    public static void main(String[]args){
     Scanner scanner=new Scanner(System.in);
     System.out.println("Enter a number;");
     long bigNum=1;
     while (true){
         System.out.print("       ");
     int number=scanner.nextInt();

     int array[]=new int[number];
     for(int i=1;i<=number;i++){
         array[number-i]=(number+1)-i;
     }
     for (int i=0;i<number;i++){
         bigNum=bigNum*array[i];
     }
     System.out.println();
     System.out.println("********************");
     System.out.println(number+" factorial is:");
System.out.println(bigNum);
         System.out.println("********************");
bigNum=1;
     System.out.println();}




    }
}
