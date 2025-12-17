import java.util.Scanner;
class PrimeOrNot
{
     public static void main(String arg[]){
     int i ;
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter a no:");
     i=sc.nextInt();
     boolean isPrime = true;
       for (int n = 2; n <= i / 2; n++){
         if (i % n == 0) {   
             isPrime = false;
             break;
         }
     }

     if (isPrime){
         System.out.println("is prime"); }    
     else{
         System.out.println("not prime"); }   
     }

}
     
