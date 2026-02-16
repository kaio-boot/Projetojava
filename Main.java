import java.util.Scanner; public class Main { public static 
    void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.print("Digite a altura da escada: "); int 
        altura = sc.nextInt(); for (int i = 1; i <= altura; 
        i++) {
            // Espaços antes dos blocos
            for (int j = 1; j <= altura - i; j++) { 
                System.out.print(" ");
            }
            // Blocos #
            for (int k = 1; k <= i; k++) { 
                System.out.print("#");
            }
            System.out.println(); // pular linha
        }
        sc.close();
    }
}
