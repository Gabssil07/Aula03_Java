import javax.swing.JOptionPane;

public class exercicio2 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(
            JOptionPane.showInputDialog("Digite um número para ver a tabuada:")
        );

        String resultado = "";
        for (int i = 1; i <= 10; i++) {
            resultado += numero + " x " + i + " = " + (numero * i) + "\n";
        }

        JOptionPane.showMessageDialog(null, resultado, "Tabuada do " + numero,JOptionPane.INFORMATION_MESSAGE);
    }
}
