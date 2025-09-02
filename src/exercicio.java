import javax.swing.JOptionPane;

public class exercicio {
    public static void main(String[] args) {
        // Pede o primeiro número
        String num1Str = JOptionPane.showInputDialog("Digite o primeiro número:");
        // Pede o segundo número
        String num2Str = JOptionPane.showInputDialog("Digite o segundo número:");

        // Converte as strings para números inteiros
        int num1 = Integer.parseInt(num1Str);
        int num2 = Integer.parseInt(num2Str);

        // Calcula a multiplicação
        int resultado = num1 * num2;

        // Exibe o resultado
        JOptionPane.showMessageDialog(null, "O resultado da multiplicação é: " + resultado);
    }
}
