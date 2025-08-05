import java.util.Scanner;

public class EjemploGit {
 static final int maximo = 1000001;
 static boolean [] esPrimo = new boolean[maximo];
 static int [] primosAcumuladas  = new int[maximo];
    public static void main(String[] args) {
        Scanner gabo = new Scanner(System.in);
        criba();
        for (int i = 1 ; i < maximo ; i++){
            primosAcumuladas[i] = primosAcumuladas[i-1] + (esPrimo[i] ? 1: 0);
        }
        while (true){
            int L = gabo.nextInt();
            int R = gabo.nextInt();

            if (L == 0 && R == 0) break;

            int totalPrimos = primosAcumuladas[R] - primosAcumuladas[L-1];
            System.out.println(totalPrimos);
        }
        gabo.close();
    }
  static void criba(){
        for (int i = 2 ; i < maximo ; i++){
            esPrimo[i] = true;
        }

        for (int i = 2 ; i * i < maximo ; i++){
            if (esPrimo[i]){
                for (int j = i * i; j< maximo ; j+=i){
                    esPrimo[j] = false;
                }
            }
        }
  }
}
