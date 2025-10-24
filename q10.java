import java.util.Scanner;
public class q9 {
    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);
     int idade, meses, dias ;
     System.out.println("digite sua idade:");
     idade= entrada .nextInt();
     meses= idade*12;
     dias= meses*365;
     System.out.println("sua idade e:" + idade + "anos");
     System.out.println("equivalente a:" + idade + meses + " meses");

    }
}
