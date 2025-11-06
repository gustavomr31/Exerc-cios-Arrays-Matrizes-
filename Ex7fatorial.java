//Gustavo Muniz Ruiz
import java.util.Scanner;
public class Ex7fatorial {
    public static int fatorial(int n){
        int resultado = 1;
        for (int i = 1; i <= n; i++){
            resultado = resultado * i;
            }
            return resultado;

        }
        public static void main(String[] args) {
            Scanner leitor = new Scanner (System.in);
            System.out.println("Insira um Número");
            int numero = leitor.nextInt();
            int fator = fatorial(numero);
            System.out.println("O fatorial de " + numero + " é: " + fator);

            
        }


}
