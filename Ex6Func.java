//Gustavo Muniz Ruiz
public class Ex6Func {

   
    public static int maiorValor(int[] vetor) {
        int maior = vetor[0];
        for (int num : vetor) {
            if (num > maior) {
                maior = num;
            }
        }
        return maior;
    }

   
    public static int menorValor(int[] vetor) {
        int menor = vetor[0];
        for (int num : vetor) {
            if (num < menor) {
                menor = num;
            }
        }
        return menor;
    }

    public static double mediaMaxMin(int[] vetor) {
        int max = maiorValor(vetor);
        int min = menorValor(vetor);
        return (max + min) / 2.0; 
    }

    public static void main(String[] args) {
        int[] valores = {3, 7, 1, 9, 4};

        System.out.println("Maior valor: " + maiorValor(valores));
        System.out.println("Menor valor: " + menorValor(valores));
        System.out.println("Média entre max e min: " + mediaMaxMin(valores));
    }
}
