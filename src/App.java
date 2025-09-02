import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a sua idade:");
        int idade = scanner.nextInt();
        if (idade >= 16) {
            System.out.println("Você já pode votar!");
        } else {
            System.out.println("Você ainda não pode votar.");
        }
        scanner.close();
    }

}
