//Gustavo Muniz Ruiz
import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner (System.in);
        System.out.println(" realizando comparação ");
        int n1 = leitor.nextInt(); 
        int n2 = leitor.nextInt();
        int maior = encontrarmax(n1, n2);
        System.out.println("O maior numero é: " + maior );
        System.out.println(" Fim da comparação ");
     }

     public static int encontrarmax(int n1, int n2 ){
        if (n1 > n2){
            return n1;
        }else{
            return n2;
        }
     }
    
}
