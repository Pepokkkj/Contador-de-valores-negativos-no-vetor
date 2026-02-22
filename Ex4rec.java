package tarefacolevatirec;

public class Ex4rec {

    public static void main(String[] args) {

        int[] vetor = {4, -2, 7, -5, 0, -1, 8};
        int tamanho = vetor.length;

        int totalNegativos = contarNegativos(vetor, tamanho);

        System.out.println("Total de números negativos = " + totalNegativos);
    }

    public static int contarNegativos(int[] vetor, int n) {

        // CONDIÇÃO DE PARADA:
        // Quando n for igual a 0, significa que todos os elementos do vetor já foram verificados.
        // Nesse caso, não há mais elementos para analisar, então retorna 0.
        if (n == 0) {
            return 0;
        }

        // A função verifica o elemento na posição (n - 1):
        // - Se for negativo, soma 1 ao resultado da chamada recursiva anterior.
        // - Se não for negativo, soma 0 ao resultado da chamada recursiva anterior.
        //
        // Forma matemática:
        // contarNegativos(n) = contarNegativos(n - 1) + 1   se vetor[n - 1] < 0
        // contarNegativos(n) = contarNegativos(n - 1) + 0   se vetor[n - 1] >= 0

        if (vetor[n - 1] < 0) {
            return 1 + contarNegativos(vetor, n - 1);
        } else {
            return contarNegativos(vetor, n - 1);
        }
    }
}