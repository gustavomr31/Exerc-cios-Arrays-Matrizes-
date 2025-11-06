//Gustavo Muniz Ruiz
import java.util.Scanner;
public class Ex5 {
    public static String Semana (int numero){
    
        
        switch (numero) {
        
            case 1:
            return "Domingo";
            
            case 2:
            return "Segunda";
            
            
            case 3:
            return "Terça";
            
            
            case 4:
            return "Quarta";
            
            
            case 5:
            return "Quinta";
            
            
            case 6:
            return "Sexta";
            
            
            case 7:
            return "Sábado";
            
            
            default:
            return "Inválido";
     }
}
    public static void main(String[] args) {
        Scanner leitor = new Scanner (System.in);
        System.out.println("Digite um Número de 1 a 7");
        int menu = leitor.nextInt();
        String resultado = Semana(menu);
        System.out.println(resultado);
       
     
      

     
        



    }




}


