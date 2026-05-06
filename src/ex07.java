import java.util.Scanner;

public class ex07 {
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println(" Escolha a Tabuada");
        int conta = sc.nextInt();
        for (int i = 1; i <= 10; i++) {

            IO.println(conta * i);
        }
    }
}

