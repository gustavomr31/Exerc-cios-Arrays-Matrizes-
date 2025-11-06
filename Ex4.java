//Gustavo Muniz Ruiz
import java.util.Scanner;
public class Ex4 {
    public static boolean ispar(int n){
        if (n % 2 == 0) {
            return true;
        }else{
            return false;
        }
    }    
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numero;

        System.out.println(" Digite Números (Digite 0 para sair) ");
        while (true){
            System.out.println("Numero: ");
            numero = leitor.nextInt();

            if (numero == 0){
                System.out.println("Encerra programa");
                break;

            }
            if(ispar(numero)){
                System.out.println("Numero par ");
            }else{
                System.out.println("Numero Impar");
            }
        }
    }
}
