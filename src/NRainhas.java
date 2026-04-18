public class NRainhas {

    static int N = 4;

    public static void main(String[] args) {
        int[] tabuleiro = new int[N];
        resolver(tabuleiro, 0);
    }

    static void resolver(int[] tabuleiro, int linha) {
        if (linha == N) {
            imprimir(tabuleiro);
            return;
        }

        for (int coluna = 0; coluna < N; coluna++) {
            if (posicionarRainha(tabuleiro, linha, coluna)) {
                tabuleiro[linha] = coluna;
                resolver(tabuleiro, linha + 1);
            }
        }
    }

    static boolean posicionarRainha(int[] tabuleiro, int linha, int coluna) {
        for (int i = 0; i < linha; i++) {
            int outraColuna = tabuleiro[i];

            if (outraColuna == coluna) return false;

            if (Math.abs(outraColuna - coluna) == Math.abs(i - linha)) return false;
        }
        return true;
    }

    static void imprimir(int[] tabuleiro) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (tabuleiro[i] == j) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}